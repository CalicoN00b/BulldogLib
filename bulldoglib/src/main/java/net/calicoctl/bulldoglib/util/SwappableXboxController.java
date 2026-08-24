package net.calicoctl.bulldoglib.util;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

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

    public Trigger b() {
        return swapCondition.getAsBoolean() ? driverController.b() : operatorController.b();
    }

    public Trigger b(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.b() : operatorController.b();
    }

    public Trigger x() {
        return swapCondition.getAsBoolean() ? driverController.x() : operatorController.x();
    }

    public Trigger x(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.x() : operatorController.x();
    }

    public Trigger y() {
        return swapCondition.getAsBoolean() ? driverController.y() : operatorController.y();
    }

    public Trigger y(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.y() : operatorController.y();
    }

    public Trigger leftBumper() {
        return swapCondition.getAsBoolean() ? driverController.leftBumper() : operatorController.leftBumper();
    }

    public Trigger leftBumper(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.leftBumper() : operatorController.leftBumper();
    }

    public Trigger rightBumper() {
        return swapCondition.getAsBoolean() ? driverController.rightBumper() : operatorController.rightBumper();
    }

    public Trigger rightBumper(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.rightBumper() : operatorController.rightBumper();
    }

    public Trigger back() {
        return swapCondition.getAsBoolean() ? driverController.back() : operatorController.back();
    }

    public Trigger back(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.back() : operatorController.back();
    }

    public Trigger start() {
        return swapCondition.getAsBoolean() ? driverController.start() : operatorController.start();
    }

    public Trigger start(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.start() : operatorController.start();
    }

    public Trigger leftStick() {
        return swapCondition.getAsBoolean() ? driverController.leftStick() : operatorController.leftStick();
    }

    public Trigger leftStick(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.leftStick() : operatorController.leftStick();
    }

    public Trigger rightStick() {
        return swapCondition.getAsBoolean() ? driverController.rightStick() : operatorController.rightStick();
    }

    public Trigger rightStick(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.rightStick() : operatorController.rightStick();
    }

    public Trigger leftTrigger() {
        return swapCondition.getAsBoolean() ? driverController.leftTrigger() : operatorController.leftTrigger();
    }

    public Trigger leftTrigger(double threshold) {
        return swapCondition.getAsBoolean() ? driverController.leftTrigger(threshold) : operatorController.leftTrigger(threshold);
    }

    public Trigger leftTrigger(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.leftTrigger() : operatorController.leftTrigger();
    }    

    public Trigger leftTrigger(double threshold, BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.leftTrigger(threshold) : operatorController.leftTrigger(threshold);
    }

    public Trigger rightTrigger() {
        return swapCondition.getAsBoolean() ? driverController.rightTrigger() : operatorController.rightTrigger();
    }

    public Trigger rightTrigger(double threshold) {
        return swapCondition.getAsBoolean() ? driverController.rightTrigger(threshold) : operatorController.rightTrigger(threshold);
    }

    public Trigger rightTrigger(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.rightTrigger() : operatorController.rightTrigger();
    }    

    public Trigger rightTrigger(double threshold, BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? driverController.rightTrigger(threshold) : operatorController.rightTrigger(threshold);
    }

    public DoubleSupplier getLeftX() {
        return () -> swapCondition.getAsBoolean() ? driverController.getLeftX() : operatorController.getLeftX();
    }

    public DoubleSupplier getLeftX(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? driverController.getLeftX() : operatorController.getLeftX();
    }

    public DoubleSupplier getRightX() {
        return () -> swapCondition.getAsBoolean() ? driverController.getRightX() : operatorController.getRightX();
    }

    public DoubleSupplier getRightX(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? driverController.getRightX() : operatorController.getRightX();
    }

    public DoubleSupplier getLeftY() {
        return () -> swapCondition.getAsBoolean() ? driverController.getLeftY() : operatorController.getLeftY();
    }

    public DoubleSupplier getLeftY(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? driverController.getLeftY() : operatorController.getLeftY();
    }

    public DoubleSupplier getRightY() {
        return () -> swapCondition.getAsBoolean() ? driverController.getRightY() : operatorController.getRightY();
    }

    public DoubleSupplier getRightY(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? driverController.getRightY() : operatorController.getRightY();
    }

    public DoubleSupplier getLeftTriggerAxis() {
        return () -> swapCondition.getAsBoolean() ? driverController.getLeftTriggerAxis() : operatorController.getLeftTriggerAxis();
    }

    public DoubleSupplier getLeftTriggerAxis(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? driverController.getLeftTriggerAxis() : operatorController.getLeftTriggerAxis();
    }

    public DoubleSupplier getRightTriggerAxis() {
        return () -> swapCondition.getAsBoolean() ? driverController.getRightTriggerAxis() : operatorController.getRightTriggerAxis();
    }

    public DoubleSupplier getRightTriggerAxis(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? driverController.getRightTriggerAxis() : operatorController.getRightTriggerAxis();
    }
    
}
