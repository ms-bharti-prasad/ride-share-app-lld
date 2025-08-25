package com.bharti.zetalld.services;

import com.bharti.zetalld.enums.RideSelectionStrategyType;
import com.bharti.zetalld.strategy.MostVacantStrategy;
import com.bharti.zetalld.strategy.PreferredVehicleStrategy;
import com.bharti.zetalld.strategy.RideSelectionStrategy;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class RideSelectionStrategyManager {
    private static Map<RideSelectionStrategyType, RideSelectionStrategy> strategies = new EnumMap<>(RideSelectionStrategyType.class);
    static {
        strategies.put(RideSelectionStrategyType.PREFERRED_VEHICLE, new PreferredVehicleStrategy());
        strategies.put(RideSelectionStrategyType.MOST_VACANT, new MostVacantStrategy());
    }

    public static RideSelectionStrategy getStrategy(RideSelectionStrategyType strategyType) {
        return strategies.get(strategyType);
    }
}
