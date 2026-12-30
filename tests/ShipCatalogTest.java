package data.ui.patrolfleet.templates.shiplist.components;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.ModManagerAPI;
import com.fs.starfarer.api.SettingsAPI;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.SectorAPI;
import com.fs.starfarer.api.combat.ShipAPI;
import com.fs.starfarer.api.combat.ShipHullSpecAPI;
import com.fs.starfarer.api.util.ListMap;
import java.lang.reflect.Proxy;
import java.util.*;
import java.util.function.BiFunction;

/** Standalone game API fixtures. No campaign, xCORE or Vaults runtime required. */
public final class ShipCatalogTest {
    private static <T> T mock(Class<T> type, BiFunction<String, Object[], Object> call) {
        return type.cast(Proxy.newProxyInstance(type.getClassLoader(), new Class<?>[]{type},
                (proxy, method, args) -> call.apply(method.getName(), args)));
    }

    public static void main(String[] args) {
        var direct = new ListMap<String>();
        direct.add("direct", "other_id");
        var variants = new ArrayList<>(List.of("mod_fallback_Variant", "station", "fighter"));
        var known = new LinkedHashSet<>(List.of("missing", "fallback", "station", "fighter", "direct"));
        var player = mock(FactionAPI.class, (name, a) -> switch (name) {
            case "getKnownShips" -> known;
            case "getAlwaysKnownShips" -> Set.of();
            default -> throw new AssertionError(name);
        });
        Global.setSector(mock(SectorAPI.class, (name, a) -> player));
        var mods = mock(ModManagerAPI.class, (name, a) -> "xcore".equals(a[0]));
        Global.setSettings(mock(SettingsAPI.class, (name, a) -> switch (name) {
            case "getModManager" -> mods;
            case "getHullIdToVariantListMap" -> direct;
            case "getAllVariantIds" -> variants;
            case "getHullSpec" -> mock(ShipHullSpecAPI.class, (method, ignored) -> switch (method) {
                case "getHullId" -> a[0];
                case "getManufacturer" -> "Design";
                case "hashCode" -> a[0].hashCode();
                case "getHints" -> a[0].equals("station") ? EnumSet.of(ShipHullSpecAPI.ShipTypeHints.STATION)
                        : EnumSet.noneOf(ShipHullSpecAPI.ShipTypeHints.class);
                case "getHullSize" -> a[0].equals("fighter") ? ShipAPI.HullSize.FIGHTER : ShipAPI.HullSize.FRIGATE;
                case "hasTag" -> false;
                default -> throw new AssertionError(method);
            });
            default -> throw new AssertionError(name);
        }));
        ShipPanelData.prepareVariants();
        assert direct.size() == 1;
        assert hulls().equals(List.of("fallback", "direct"));
        ShipPanelData.reinit(true);
        var old = ShipPanelData.learnedShips.get(0);
        assert ShipPanelData.isLearned(old);
        variants.set(0, "missing_Hull");
        assert hulls().equals(List.of("missing", "direct"));
        ShipPanelData.reinit(true);
        assert !ShipPanelData.isLearned(old);
        assert ShipPanelData.getShipManInfo().get("All designs") == 2;
        ShipPanelData.clearVariants();
        assert hulls().equals(List.of("missing", "direct"));
    }

    private static List<String> hulls() {
        return ShipPanelData.getLearnedShipPackages(true).stream().map(ShipHullSpecAPI::getHullId).toList();
    }
}
