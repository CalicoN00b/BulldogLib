package net.calicoctl.bulldoglib.util;

import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;

/**
 * Class for streamlining the controller swapping process.
 * Created to make the dreams of DK-Ian swap or Addie-Owen swap much more achievable.
 * <p>
 * <strong>NOTE: This class has not yet been tested, so the swapping may not work fully as intended.
 * A Command may not be handed off to a swapped controller until the original controller lets go of the button bind</strong>
 */
public class SwappableXboxController {

    private CommandXboxController driverController;
    private CommandXboxController operatorController;
    private BooleanSupplier swapCondition;

    public SwappableXboxController(CommandXboxController driverController, CommandXboxController operatorController, BooleanSupplier swapCondition) {
        this.driverController = driverController;
        this.operatorController = operatorController;
        this.swapCondition = swapCondition;
    }

    /**
     * Returns a Trigger instance of the A button on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The A button on the driver controller if the swap condition is false, 
     *      otherwise the A button on the operator controller.
     */
    public Trigger a() {
        return swapCondition.getAsBoolean() ? operatorController.a() : driverController.a();
    }

    /**
     * Returns a Trigger instance of the A button on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The A button on the driver controller if the alternate condition is false, 
     *      otherwise the A button on the operator controller.
     */
    public Trigger a(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.a() : driverController.a();
    }

    /**
     * Returns a Trigger instance of the B button on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The B button on the driver controller if the swap condition is false, 
     *      otherwise the B button on the operator controller.
     */
    public Trigger b() {
        return swapCondition.getAsBoolean() ? operatorController.b() : driverController.b();
    }

    /**
     * Returns a Trigger instance of the B button on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The B button on the driver controller if the alternate condition is false, 
     *      otherwise the B button on the operator controller.
     */
    public Trigger b(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.b() : driverController.b();
    }

    /**
     * Returns a Trigger instance of the X button on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The X button on the driver controller if the swap condition is false, 
     *      otherwise the X button on the operator controller.
     */
    public Trigger x() {
        return swapCondition.getAsBoolean() ? operatorController.x() : driverController.x();
    }

    /**
     * Returns a Trigger instance of the X button on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The X button on the driver controller if the alternate condition is false, 
     *      otherwise the X button on the operator controller.
     */
    public Trigger x(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.x() : driverController.x();
    }

    /**
     * Returns a Trigger instance of the Y button on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Y button on the driver controller if the swap condition is false, 
     *      otherwise the Y button on the operator controller.
     */
    public Trigger y() {
        return swapCondition.getAsBoolean() ? operatorController.y() : driverController.y();
    }

    /**
     * Returns a Trigger instance of the Y button on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Y button on the driver controller if the alternate condition is false, 
     *      otherwise the Y button on the operator controller.
     */
    public Trigger y(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.y() : driverController.y();
    }

    /**
     * Returns a Trigger instance of the Left Bumper on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Left Bumper on the driver controller if the swap condition is false, 
     *      otherwise the Left Bumper on the operator controller.
     */
    public Trigger leftBumper() {
        return swapCondition.getAsBoolean() ? operatorController.leftBumper() : driverController.leftBumper();
    }

    /**
     * Returns a Trigger instance of the Left Bumper on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Left Bumper on the driver controller if the alternate condition is false, 
     *      otherwise the Left Bumper on the operator controller.
     */
    public Trigger leftBumper(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.leftBumper() : driverController.leftBumper();
    }

    /**
     * Returns a Trigger instance of the Right Bumper button on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Right Bumper button on the driver controller if the swap condition is false, 
     *      otherwise the Right Bumper button on the operator controller.
     */
    public Trigger rightBumper() {
        return swapCondition.getAsBoolean() ? operatorController.rightBumper() : driverController.rightBumper();
    }

    /**
     * Returns a Trigger instance of the Right Bumper on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Right Bumper on the driver controller if the alternate condition is false, 
     *      otherwise the Right Bumper on the operator controller.
     */
    public Trigger rightBumper(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.rightBumper() : driverController.rightBumper();
    }

    /**
     * Returns a Trigger instance of the Back button on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Back button on the driver controller if the swap condition is false, 
     *      otherwise the Back button on the operator controller.
     */
    public Trigger back() {
        return swapCondition.getAsBoolean() ? operatorController.back() : driverController.back();
    }

    /**
     * Returns a Trigger instance of the Back button on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Back button on the driver controller if the alternate condition is false, 
     *      otherwise the Back button on the operator controller.
     */
    public Trigger back(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.back() : driverController.back();
    }

    /**
     * Returns a Trigger instance of the Start button on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Start button on the driver controller if the swap condition is false, 
     *      otherwise the Start button on the operator controller.
     */
    public Trigger start() {
        return swapCondition.getAsBoolean() ? operatorController.start() : driverController.start();
    }

    /**
     * Returns a Trigger instance of the Start button on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Start button on the driver controller if the alternate condition is false, 
     *      otherwise the Start button on the operator controller.
     */
    public Trigger start(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.start() : driverController.start();
    }

    /**
     * Returns a Trigger instance of the Left Stick on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Left Stick on the driver controller if the swap condition is false, 
     *      otherwise the Left Stick on the operator controller.
     */
    public Trigger leftStick() {
        return swapCondition.getAsBoolean() ? operatorController.leftStick() : driverController.leftStick();
    }

    /**
     * Returns a Trigger instance of the Left Stick on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Left Stick on the driver controller if the alternate condition is false, 
     *      otherwise the Left Stick on the operator controller.
     */
    public Trigger leftStick(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.leftStick() : driverController.leftStick();
    }

    /**
     * Returns a Trigger instance of the Right Stick on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Right Stick on the driver controller if the swap condition is false, 
     *      otherwise the Right Stick on the operator controller.
     */
    public Trigger rightStick() {
        return swapCondition.getAsBoolean() ? operatorController.rightStick() : driverController.rightStick();
    }

    /**
     * Returns a Trigger instance of the Right Stick on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Right Stick on the driver controller if the alternate condition is false, 
     *      otherwise the Right Stick on the operator controller.
     */
    public Trigger rightStick(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.rightStick() : driverController.rightStick();
    }

    /**
     * Returns a Trigger instance of the Left Trigger on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Left Trigger on the driver controller if the swap condition is false, 
     *      otherwise the Left Trigger on the operator controller.
     */
    public Trigger leftTrigger() {
        return swapCondition.getAsBoolean() ? operatorController.leftTrigger() : driverController.leftTrigger();
    }

    /**
     * Returns a Trigger instance of the Left Trigger on the Xbox controller,
     * depending on the state of the swap condition.
     * @param threshold The minimum axis [0, 1] for the returned Trigger to be true.
     * @return The Left Trigger on the driver controller if the swap condition is false, 
     *      otherwise the Left Trigger on the operator controller.
     */
    public Trigger leftTrigger(double threshold) {
        return swapCondition.getAsBoolean() ? operatorController.leftTrigger(threshold) : driverController.leftTrigger(threshold);
    }

    /**
     * Returns a Trigger instance of the Left Trigger on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Left Trigger on the driver controller if the alternate condition is false, 
     *      otherwise the Left Trigger on the operator controller.
     */
    public Trigger leftTrigger(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.leftTrigger() : driverController.leftTrigger();
    }    

    /**
     * Returns a Trigger instance of the Left Trigger on the Xbox controller,
     * depending on the state of the swap condition.
     * @param threshold The minimum axis [0, 1] for the returned Trigger to be true.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Left Trigger on the driver controller if the swap condition is false, 
     *      otherwise the Left Trigger on the operator controller.
     */
    public Trigger leftTrigger(double threshold, BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.leftTrigger(threshold) : driverController.leftTrigger(threshold);
    }

    /**
     * Returns a Trigger instance of the Right Trigger on the Xbox controller,
     * depending on the state of the swap condition.
     * @return The Right Trigger on the driver controller if the swap condition is false, 
     *      otherwise the Right Trigger on the operator controller.
     */
    public Trigger rightTrigger() {
        return swapCondition.getAsBoolean() ? operatorController.rightTrigger() : driverController.rightTrigger();
    }

    /**
     * Returns a Trigger instance of the Right Trigger on the Xbox controller,
     * depending on the state of the swap condition.
     * @param threshold The minimum axis [0, 1] for the returned Trigger to be true.
     * @return The Right Trigger on the driver controller if the swap condition is false, 
     *      otherwise the Right Trigger on the operator controller.
     */
    public Trigger rightTrigger(double threshold) {
        return swapCondition.getAsBoolean() ? operatorController.rightTrigger(threshold) : driverController.rightTrigger(threshold);
    }

    /**
     * Returns a Trigger instance of the Right Trigger on the Xbox controller,
     * depending on the state of the alternate condition.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Right Trigger on the driver controller if the alternate condition is false, 
     *      otherwise the Right Trigger on the operator controller.
     */
    public Trigger rightTrigger(BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.rightTrigger() : driverController.rightTrigger();
    }    

    /**
     * Returns a Trigger instance of the Right Trigger on the Xbox controller,
     * depending on the state of the swap condition.
     * @param threshold The minimum axis [0, 1] for the returned Trigger to be true.
     * @param alternateCondition An alternate condition for swapping the Trigger to use.
     * @return The Right Trigger on the driver controller if the swap condition is false, 
     *      otherwise the Right Trigger on the operator controller.
     */
    public Trigger rightTrigger(double threshold, BooleanSupplier alternateCondition) {
        return alternateCondition.getAsBoolean() ? operatorController.rightTrigger(threshold) : driverController.rightTrigger(threshold);
    }

    /**
     * Returns a DoubleSupplier of the X axis value of the left stick of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @return The X axis value of the left stick of the driver controller if the swap condition is false,
     *      otherwise the X axis value of the left stick of the operator controller.
     */
    public DoubleSupplier getLeftX() {
        return () -> swapCondition.getAsBoolean() ? operatorController.getLeftX() : driverController.getLeftX();
    }

    /**
     * Returns a DoubleSupplier of the X axis value of the left stick of the controller,
     * depending on the state of the alternate condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the alternate condition</strong>
     * @param alternateCondition An alternate condition for swapping the returned axis between controllers
     * @return The X axis value of the left stick of the driver controller if the alternate condition is false,
     *      otherwise the X axis value of the left stick of the operator controller.
     */
    public DoubleSupplier getLeftX(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? operatorController.getLeftX() : driverController.getLeftX();
    }

    /**
     * Returns a DoubleSupplier of the X axis value of the right stick of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @return The X axis value of the right stick of the driver controller if the swap condition is false,
     *      otherwise the X axis value of the right stick of the operator controller.
     */
    public DoubleSupplier getRightX() {
        return () -> swapCondition.getAsBoolean() ? operatorController.getRightX() : driverController.getRightX();
    }

    /**
     * Returns a DoubleSupplier of the X axis value of the right stick of the controller,
     * depending on the state of the alternate condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the alternate condition</strong>
     * @param alternateCondition An alternate condition for swapping the returned axis between controllers
     * @return The X axis value of the right stick of the driver controller if the alternate condition is false,
     *      otherwise the X axis value of the right stick of the operator controller.
     */
    public DoubleSupplier getRightX(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? operatorController.getRightX() : driverController.getRightX();
    }

    /**
     * Returns a DoubleSupplier of the Y axis value of the left stick of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @return The Y axis value of the left stick of the driver controller if the swap condition is false,
     *      otherwise the Y axis value of the left stick of the operator controller.
     */
    public DoubleSupplier getLeftY() {
        return () -> swapCondition.getAsBoolean() ? operatorController.getLeftY() : driverController.getLeftY();
    }

    /**
     * Returns a DoubleSupplier of the Y axis value of the left stick of the controller,
     * depending on the state of the alternate condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the alternate condition</strong>
     * @param alternateCondition An alternate condition for swapping the returned axis between controllers
     * @return The Y axis value of the left stick of the driver controller if the alternate condition is false,
     *      otherwise the Y axis value of the left stick of the operator controller.
     */
    public DoubleSupplier getLeftY(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? operatorController.getLeftY() : driverController.getLeftY();
    }

    /**
     * Returns a DoubleSupplier of the Y axis value of the right stick of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @return The Y axis value of the right stick of the driver controller if the swap condition is false,
     *      otherwise the Y axis value of the right stick of the operator controller.
     */
    public DoubleSupplier getRightY() {
        return () -> swapCondition.getAsBoolean() ? operatorController.getRightY() : driverController.getRightY();
    }

    /**
     * Returns a DoubleSupplier of the Y axis value of the right stick of the controller,
     * depending on the state of the alternate condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the alternate condition</strong>
     * @param alternateCondition An alternate condition for swapping the returned axis between controllers
     * @return The Y axis value of the right stick of the driver controller if the alternate condition is false,
     *      otherwise the Y axis value of the right stick of the operator controller.
     */
    public DoubleSupplier getRightY(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? operatorController.getRightY() : driverController.getRightY();
    }

    /**
     * Returns a DoubleSupplier of the value of the Left Trigger axis of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @return The value of the Left Trigger axis of the driver controller if the swap condition is false,
     *      otherwise the value of the Left Trigger axis of the operator controller.
     */
    public DoubleSupplier getLeftTriggerAxis() {
        return () -> swapCondition.getAsBoolean() ? operatorController.getLeftTriggerAxis() : driverController.getLeftTriggerAxis();
    }

    /**
     * Returns a DoubleSupplier of the value of the Left Trigger axis of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @param alternateCondition An alternate condition for swapping the returned axis between controllers
     * @return The value of the Left Trigger axis of the driver controller if the swap condition is false,
     *      otherwise the value of the Left Trigger axis of the operator controller.
     */
    public DoubleSupplier getLeftTriggerAxis(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? operatorController.getLeftTriggerAxis() : driverController.getLeftTriggerAxis();
    }

    /**
     * Returns a DoubleSupplier of the value of the Right Trigger axis of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @return The value of the Right Trigger axis of the driver controller if the swap condition is false,
     *      otherwise the value of the Right Trigger axisof the operator controller.
     */
    public DoubleSupplier getRightTriggerAxis() {
        return () -> swapCondition.getAsBoolean() ? operatorController.getRightTriggerAxis() : driverController.getRightTriggerAxis();
    }

    /**
     * Returns a DoubleSupplier of the value of the Right Trigger axis of the controller,
     * depending on the state of the swap condition.
     * <p>
     * <strong>NOTE: This value SHOULD <i>actively</i> swap depending on the state of the swap condition</strong> 
     * @param alternateCondition An alternate condition for swapping the returned axis between controllers
     * @return The value of the Right Trigger axis of the driver controller if the swap condition is false,
     *      otherwise the value of the Right Trigger axis of the operator controller.
     */
    public DoubleSupplier getRightTriggerAxis(BooleanSupplier alternateCondition) {
        return () -> alternateCondition.getAsBoolean() ? operatorController.getRightTriggerAxis() : driverController.getRightTriggerAxis();
    }
    
}
