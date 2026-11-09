package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="Shooting Auto", group="Robot")
public class ShootAUTO extends LinearOpMode {
    private final ElapsedTime runtime = new ElapsedTime();
    private OmniDriveController driveController;

    @Override
    public void runOpMode() throws InterruptedException {
        RobotHardware hardware = new RobotHardware(hardwareMap);
        driveController = new OmniDriveController(hardware);

        // Wait for driver to press start
        telemetry.addLine("Robot Ready.");
        telemetry.update();

        waitForStart();
        runtime.reset();


        while (opModeIsActive())
        {
            hardware.shootMotor.setVelocity(RobotUtility.Shoot_Power * hardware.shootMotorMaxTicks);

            if (runtime.seconds() < 15f){
                driveController.moveRobot(0f, 0,0);
                hardware.intakeMotor.setVelocity(RobotUtility.FRONT_INTAKE_POWER  * hardware.intakeMotorMaxTicks);
                hardware.intakeStage2.setVelocity(RobotUtility.MIDDLE_INTAKE_POWER  * hardware.intake2MotorMaxTicks);
            }
            else
                break;
        }

        hardware.intakeMotor.setVelocity(0);
        hardware.intakeStage2.setVelocity(0);
        hardware.shootMotor.setVelocity(0);


        telemetry.addLine("Robot Is Now Parked.");
        telemetry.update();
        
    }
}
