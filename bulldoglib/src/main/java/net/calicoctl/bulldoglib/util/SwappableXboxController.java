package net.calicoctl.bulldoglib.util;

import java.util.function.BooleanSupplier;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

public class SwappableXboxController {

    private CommandXboxController driverController;
    private CommandXboxController operatorController;
    private BooleanSupplier swapCondition;

    public SwappableXboxController(CommandXboxController driverController, CommandXboxController operatorController, BooleanSupplier swapCondition) {
        this.driverController = driverController;
        this.operatorController = operatorController;
        this.swapCondition = swapCondition;
    }

    public Trigger a() {
        return swapCondition.getAsBoolean() ? driverController.a() : operatorController.a();
    }

    public Trigger a(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.a() : operatorController.a();
    }
    
}
