// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot.stubs;

/**
 * A simplified stub class that simulates the API of a common "smart" motor controller.
 *
 * <p>Has no real hardware functionality. In simulation it acts as an ideal motor: velocity
 * setpoints are reached instantly, position setpoints are reached instantly, and the encoder
 * integrates the velocity each time {@link #simulationUpdate(double)} is called.
 */
public class ExampleSmartMotorController {
  public enum PIDMode {
    POSITION,
    VELOCITY,
    MOVEMENT_WITCHCRAFT
  }

  /** Encoder speed at full throttle in simulation, in encoder units per second. */
  private static final double SIM_FREE_SPEED = 1.0;

  double value;

  // Simulated encoder state
  private double simPosition;
  private double simVelocity;

  /**
   * Creates a new ExampleSmartMotorController.
   *
   * @param port The port for the controller.
   */
  public ExampleSmartMotorController(int port) {}

  /**
   * Example method for setting the PID gains of the smart controller.
   *
   * @param kp The proportional gain.
   * @param ki The integral gain.
   * @param kd The derivative gain.
   */
  public void setPID(double kp, double ki, double kd) {}

  /**
   * Example method for setting the setpoint of the smart controller in PID mode.
   *
   * @param mode The mode of the PID controller.
   * @param setpoint The controller setpoint.
   */
  public void setSetpoint(PIDMode mode, double setpoint) {
    switch (mode) {
      case VELOCITY -> simVelocity = setpoint;
      case POSITION -> {
        simPosition = setpoint;
        simVelocity = 0;
      }
      default -> {}
    }
  }

  /**
   * Example method for setting the voltage supplied to the motor.
   *
   * @param volts How many volts to apply to the motor.
   */
  public void setVoltage(int volts) {
    setThrottle(volts / 12.0);
  }

  /**
   * Places this motor controller in follower mode.
   *
   * @param leader The leader to follow.
   */
  public void follow(ExampleSmartMotorController leader) {}

  /**
   * Returns the encoder distance.
   *
   * @return The current encoder distance.
   */
  public double getEncoderDistance() {
    return simPosition;
  }

  /**
   * Returns the encoder rate.
   *
   * @return The current encoder rate.
   */
  public double getEncoderRate() {
    return simVelocity;
  }

  /** Resets the encoder to zero distance. */
  public void resetEncoder() {
    simPosition = 0;
  }

  public void setThrottle(double throttle) {
    value = throttle;
    simVelocity = throttle * SIM_FREE_SPEED;
  }

  public double getThrottle() {
    return value;
  }

  public void setInverted(boolean isInverted) {}

  public boolean getInverted() {
    return false;
  }

  public void disable() {
    setThrottle(0);
  }

  public void stopMotor() {
    setThrottle(0);
  }

  /**
   * Advances the simulated encoder by integrating the current velocity. Call once per loop in
   * simulation only.
   *
   * @param dtSeconds Time since the last update, in seconds.
   */
  public void simulationUpdate(double dtSeconds) {
    simPosition += simVelocity * dtSeconds;
  }
}
