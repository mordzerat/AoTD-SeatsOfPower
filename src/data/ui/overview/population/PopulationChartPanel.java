package data.ui.overview.population;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.input.InputEventAPI;
import com.fs.starfarer.api.ui.CustomPanelAPI;
import com.fs.starfarer.api.ui.PositionAPI;
import data.scripts.managers.AoTDFactionManager;
import data.ui.basecomps.ExtendUIPanelPlugin;
import org.lwjgl.opengl.GL11;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class PopulationChartPanel implements ExtendUIPanelPlugin {
    private record Slice(Color color, float[] points) {}
    private static final float[] OUTLINE = arc(0f, 360f);
    private final List<Slice> slices = new ArrayList<>();
    private final CustomPanelAPI mainPanel;

    public PopulationChartPanel(float size) {
        this(size, false);
    }

    public PopulationChartPanel(float size, boolean displaySector) {
        this(size, PopulationSnapshot.capture(displaySector));
    }

    PopulationChartPanel(float size, PopulationSnapshot population) {
        mainPanel = Global.getSettings().createCustom(size, size, this);
        float angle = 0;
        for (int i = 0; i < population.slices().size(); i++) {
            var row = population.slices().get(i);
            Color color = row.market() == null ? row.faction().getBaseUIColor()
                    : AoTDFactionManager.getInstance().getMarketColor(row.market().getId());
            float end = i + 1 == population.slices().size() ? 360f : angle + 360f * row.share();
            slices.add(new Slice(color.darker(), arc(angle, end)));
            angle = end;
        }
    }

    // Use the outline's one-degree resolution for each slice and preserve exact endpoints.
    static float[] arc(float start, float end) {
        int segments = Math.max(1, Math.min(360, (int) Math.ceil(Math.abs(end - start))));
        float[] points = new float[2 * (segments + 1)];
        for (int i = 0; i <= segments; i++) {
            double angle = Math.toRadians(start + ((double) end - start) * i / segments);
            points[i * 2] = (float) Math.cos(angle);
            points[i * 2 + 1] = (float) Math.sin(angle);
        }
        return points;
    }

    @Override
    public CustomPanelAPI getMainPanel() {
        return mainPanel;
    }

    @Override
    public void createUI() {
    }

    @Override
    public void positionChanged(PositionAPI position) {
    }

    @Override
    public void renderBelow(float alphaMult) {
    }

    @Override
    public void render(float alphaMult) {
        if (slices.isEmpty()) return;
        PositionAPI position = mainPanel.getPosition();
        float cx = position.getCenterX();
        float cy = position.getCenterY();
        float radius = position.getWidth() / 2;

        GL11.glPushAttrib(GL11.GL_ENABLE_BIT | GL11.GL_LINE_BIT | GL11.GL_CURRENT_BIT |
                GL11.GL_COLOR_BUFFER_BIT | GL11.GL_HINT_BIT);
        GL11.glEnable(GL11.GL_BLEND);
        GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glEnable(GL11.GL_LINE_SMOOTH);
        GL11.glHint(GL11.GL_LINE_SMOOTH_HINT, GL11.GL_NICEST);

        for (Slice slice : slices) {
            Color color = slice.color();
            GL11.glColor4f(color.getRed() / 255f, color.getGreen() / 255f, color.getBlue() / 255f,
                    color.getAlpha() / 255f * alphaMult);
            GL11.glBegin(GL11.GL_TRIANGLE_FAN);
            GL11.glVertex2f(cx, cy);
            float[] points = slice.points();
            for (int i = 0; i < points.length; i += 2) {
                GL11.glVertex2f(cx + points[i] * radius, cy + points[i + 1] * radius);
            }
            GL11.glEnd();
        }

        GL11.glLineWidth(1.5f);
        GL11.glColor4f(1f, 1f, 1f, alphaMult);
        GL11.glBegin(GL11.GL_LINE_LOOP);
        for (int i = 0; i < OUTLINE.length - 2; i += 2) {
            GL11.glVertex2f(cx + OUTLINE[i] * radius, cy + OUTLINE[i + 1] * radius);
        }
        GL11.glEnd();
        GL11.glPopAttrib();
    }

    @Override
    public void advance(float amount) {
    }

    @Override
    public void processInput(List<InputEventAPI> events) {
    }

    @Override
    public void buttonPressed(Object buttonId) {
    }
}
