package data.ui.overview;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.impl.campaign.ids.Commodities;
import com.fs.starfarer.api.input.InputEventAPI;
import com.fs.starfarer.api.ui.CustomPanelAPI;
import com.fs.starfarer.api.ui.PositionAPI;
import com.fs.starfarer.api.ui.TooltipMakerAPI;
import data.industry.NovaExploraria;
import data.ui.ambitions.AmbitionPanel;
import data.ui.basecomps.ExtendUIPanelPlugin;
import data.ui.basecomps.FactionBonusPanel;
import data.ui.basecomps.FactionFlagButtonComponent;
import data.ui.basecomps.FactionXPPanel;
import data.ui.overview.capitalbuilding.BaseCapitalButton;
import data.ui.overview.marketdata.FactionAllData;
import data.ui.overview.marketdata.FactionMarketData;
import data.ui.overview.marketdata.UIData;
import data.ui.overview.population.PopulationChartPanel;
import data.ui.overview.population.PopulationPanel;
import data.ui.timeline.FactionTimelineGoalsPanel;
import data.ui.timeline.FactionTimelineViewerComponent;

import java.util.List;

public class OverviewPanel implements ExtendUIPanelPlugin {
    float goalsWidth = 400;
    CustomPanelAPI mainPanel;
    OverviewShortInfoPanel shortInfoPanel;
    String current;
    CustomPanelAPI currentPanel;
    PopulationPanel populationPanel;
    FactionAllData  commodityData;
    AmbitionPanel panel;
    public OverviewPanel(float width, float height) {
        this(width, height, false);
    }

    public OverviewPanel(float width, float height, boolean defer) {
        mainPanel = Global.getSettings().createCustom(width, height, this);
        if (!defer) createUI();
    }

    public boolean isInitialized() {
        return shortInfoPanel != null;
    }

    public void initalizeCurrentPanel() {
        if (currentPanel != null) {
            mainPanel.removeComponent(currentPanel);
        }
        float width = mainPanel.getPosition().getWidth() - 410;
        float height = mainPanel.getPosition().getHeight();
        // Each constructor already creates its UI. Only refresh the visible page.
        if (current.equals("pop")) {
            if (populationPanel == null) populationPanel = new PopulationPanel(width, height);
            else populationPanel.createUI();
            currentPanel =populationPanel.getMainPanel();
        }
        if (current.equals("ambition")) {
            if (panel == null) panel = new AmbitionPanel(width - 5, height);
            else panel.createUI();
            currentPanel = panel.getMainPanel();
        }
        if (current.equals("colonies")) {
            BaseCapitalButton button = NovaExploraria.getNova().createButton(850,130);
            button.createUI();
            currentPanel = button.getMainPanel();
        }
        if (current.equals("commodities")) {
            if (commodityData == null) commodityData = new FactionAllData(width, height);
            else commodityData.createUI();
            currentPanel =commodityData.getMainPanel();
        }
        mainPanel.addComponent(currentPanel).inTL(405, 0);
    }

    public void createUI() {
        float width = mainPanel.getPosition().getWidth();
        float height = mainPanel.getPosition().getHeight();

        float widthT = width * 0.5f - 10f;
        float heightT = height - 160;

        if(shortInfoPanel==null){
            shortInfoPanel = new OverviewShortInfoPanel(400, height);
            current = shortInfoPanel.current;
            mainPanel.addComponent(shortInfoPanel.getMainPanel()).inTL(0, 0);
        }


        UIData.recompute(width - 410);
        initalizeCurrentPanel();

    }

    @Override
    public CustomPanelAPI getMainPanel() {
        return mainPanel;
    }

    @Override
    public void positionChanged(PositionAPI position) {

    }

    @Override
    public void renderBelow(float alphaMult) {

    }

    @Override
    public void render(float alphaMult) {

    }

    @Override
    public void advance(float amount) {
        if (shortInfoPanel != null && shortInfoPanel.recreateUI) {
            shortInfoPanel.recreateUI = false;
            this.current = shortInfoPanel.current;
            initalizeCurrentPanel();
        }
    }

    @Override
    public void processInput(List<InputEventAPI> events) {

    }

    @Override
    public void buttonPressed(Object buttonId) {

    }
}
