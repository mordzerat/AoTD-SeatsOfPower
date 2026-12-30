package data.ui.overview.population;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.SettingsAPI;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorAPI;
import com.fs.starfarer.api.campaign.econ.EconomyAPI;
import com.fs.starfarer.api.campaign.econ.MarketAPI;
import data.scripts.managers.AoTDFactionManager;

import java.awt.Color;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/** Run in a standalone JVM with -ea and the game libraries on the classpath. */
public final class PopulationSnapshotTest {
    private static int reads;

    private static <T> T stub(Class<T> type, Function<String, Object> method) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type},
                (proxy, called, args) -> method.apply(called.getName())));
    }

    public static void main(String[] args) {
        Global.setSettings(stub(SettingsAPI.class, method -> switch (method) {
            case "getFloat" -> 1f;
            case "getInt" -> 0;
            case "getColor" -> Color.WHITE;
            default -> false;
        }));
        List<MarketAPI> markets = new ArrayList<>();
        List<FactionAPI> factions = new ArrayList<>();
        for (int i = 0; i < 40; i++) {
            int index = i;
            FactionAPI faction = stub(FactionAPI.class,
                    name -> name.equals("isPlayerFaction") ? index == 0 : index % 7 != 0);
            factions.add(faction);
            for (int j = 0; j < 10; j++) {
                int position = j;
                markets.add(stub(MarketAPI.class, name -> switch (name) {
                    case "getFaction" -> faction;
                    case "getSize" -> 3 + (index + position) % 5;
                    case "hasTag" -> position == 1 && index % 5 == 0;
                    case "isInEconomy" -> position != 2 || index != 4;
                    default -> throw new AssertionError(name);
                }));
            }
        }
        var economy = stub(EconomyAPI.class, name -> {
            reads++;
            return new ArrayList<>(markets);
        });
        Global.setSector(stub(SectorAPI.class, name -> switch (name) {
            case "getAllFactions" -> factions;
            case "getEconomy" -> economy;
            case "getPlayerFaction", "getFaction" -> factions.get(0);
            default -> throw new AssertionError(name);
        }));
        var sector = PopulationSnapshot.capture(true);
        var local = PopulationSnapshot.capture(false);
        assert reads == 2;
        assert sector.sectorSize() == AoTDFactionManager.getSizeOfSector();
        assert local.playerSize() == AoTDFactionManager.getTotalSize(factions.get(0));
        var sorted = AoTDFactionManager.getAllFactionsRelevant();
        assert sector.slices().size() == sorted.size();
        for (int i = 0; i < sorted.size(); i++) {
            var row = sector.slices().get(i);
            assert row.faction() == sorted.get(i);
            assert row.share() == AoTDFactionManager.getPercentageOfFactionInSector(row.faction());
        }
        assert local.slices().size() == 9;
        for (var row : local.slices()) {
            assert row.share() == AoTDFactionManager.getPercentageOfPopulationOnMarket(row.market());
        }
        var quarter = PopulationChartPanel.arc(0, 90);
        assert quarter.length == 182;
        assert quarter[0] == 1 && quarter[1] == 0;
        assert Math.abs(quarter[180]) < 1e-6 && quarter[181] == 1;
        markets.clear();
        assert PopulationSnapshot.capture(true).slices().isEmpty();
    }
}
