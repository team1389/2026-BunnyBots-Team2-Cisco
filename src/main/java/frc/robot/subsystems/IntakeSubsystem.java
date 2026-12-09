package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.controls.NeutralOut;
import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;
import frc.robot.Constants;

public class IntakeSubsystem extends SubsystemBase {
    
    private final TalonFX intakeMotor;

    public IntakeSubsystem() {
        this.intakeMotor = new TalonFX(Constants.intakeCanID);
    }

  public void setRollerVoltage(double volts) {
    intakeMotor.setControl(new VoltageOut(volts));
  }

  public void stopRoller() {
    intakeMotor.setControl(new NeutralOut());
  }

} 