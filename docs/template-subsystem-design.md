# Subsystem Name

IntakeSubsystem

## Hardware

- Actuators: Kraken X44 motor (only one used)
- Encoders: No encoders
- Sensors: No sensors
- CAN IDs: 10

## Capabilities

- When given a positive input voltage, the system will intake an object
- When given a negative input voltage, the system will outtake an object

## Key Parameters

- intakeTargetVoltage - voltage applied to the motor to make the intake roller spin

## Code files

- Subsystem: src/main/java/frc/robot/subsystems/IntakeSubsystem.java
- Commands: src/main/java/frc/robot/commands/IntakeCmd.java

## Vendor Dependencies

- Phoenix6 for Kraken motor

## Test

- test in simulation with Xbox controller, test intaking and outtaking on actual robot

## Common Issues

- none known

## Notes 


## References

- [CAD design](https://cad.onshape.com/documents/964cb2d3ac4d75b017fae383/w/6d6bc75437c1fa975d695954/e/32d74c8bb8e7bfb5e28f8251?renderMode=0&uiState=6b19e74b0874f5a8fd035d75)
- Documentation: WPILib template java command robot
