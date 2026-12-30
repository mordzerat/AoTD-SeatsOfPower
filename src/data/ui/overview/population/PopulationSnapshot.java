package data.ui.overview.population;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.campaign.FactionAPI;
import com.fs.starfarer.api.campaign.econ.MarketAPI;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;

/** One economy pass per population view. The chart and legend share the same totals. */
record PopulationSnapshot(int playerSize, int sectorSize, List<Row> slices, List<Row> legend) {
    record Row(FactionAPI faction, MarketAPI market, int size, float share) {}

    static PopulationSnapshot capture(boolean sector) {
        var campaign = Global.getSector();
        var player = campaign.getPlayerFaction();
        var totals = new IdentityHashMap<FactionAPI, Integer>();
        List<MarketAPI> local = new ArrayList<>();
        int sectorSize = 0;
        for (MarketAPI market : campaign.getEconomy().getMarketsCopy()) {
            FactionAPI faction = market.getFaction();
            if (faction == null || !(faction.isShowInIntelTab() || faction.isPlayerFaction())) continue;
            boolean outpost = market.hasTag("nex_playerOutpost");
            // Match the existing faction and sector totals, including their different filters.
            if (faction == player && outpost) continue;
            totals.merge(faction, market.getSize(), Integer::sum);
            if (!outpost && market.isInEconomy()) sectorSize += market.getSize();
            if (faction == player) local.add(market);
        }

        int playerSize = totals.getOrDefault(player, 0);
        List<Row> rows = new ArrayList<>();
        if (sector) {
            for (FactionAPI faction : campaign.getAllFactions()) {
                int size = totals.getOrDefault(faction, 0);
                if (size > 0) rows.add(new Row(faction, null, size, sectorSize == 0 ? 0 : (float) size / sectorSize));
            }
        } else {
            for (MarketAPI market : local) {
                int size = market.getSize();
                rows.add(new Row(null, market, size, playerSize == 0 ? 0 : (float) size / playerSize));
            }
        }
        List<Row> legend = rows.stream().sorted(Comparator.comparingInt(Row::size).reversed()).toList();
        // Local slices follow market order, while both legends sort by size.
        return new PopulationSnapshot(playerSize, sectorSize, sector ? legend : rows, legend);
    }
}
