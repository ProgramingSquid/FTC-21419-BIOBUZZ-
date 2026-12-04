package org.firstinspires.ftc.teamcode;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp(name="OmniDrive_LinearOpMode_Delegated", group="Robot")
public class LinearOpModeDelegatedController extends LinearOpMode {

    private final ElapsedTime runtime = new ElapsedTime();
    private OmniDriveController driveController;
    private boolean activateFlywheel; //Used to determine rather not to run the shooting flywheel. This is used for toggle input behavior.


    @Override
    public void runOpMode() {
        RobotHardware hardware = new RobotHardware(hardwareMap);
        driveController = new OmniDriveController(hardware);

        // Wait for driver to press start
        telemetry.addLine("Robot Ready.");
        telemetry.update();

        waitForStart();
        runtime.reset();


        while (opModeIsActive()) {
            telemetry.addData("Status", "Run Time: " + runtime.toString());

            //handleAutoDrive();
            handleDrive();

            driveController.printHeader(telemetry);
            driveController.printMotorPowerInfo(telemetry);

            if(gamepad2.yWasReleased())
                activateFlywheel = !activateFlywheel;

            if(activateFlywheel)
                hardware.shootMotor.setVelocity(RobotUtility.Shoot_Power * hardware.shootMotorMaxTicks);
            else
                hardware.shootMotor.setVelocity(0f);

            if(gamepad2.left_trigger_pressed) //Front Intake
                hardware.intakeMotor.setVelocity(RobotUtility.FRONT_INTAKE_POWER * hardware.intakeMotorMaxTicks);
            else if (gamepad2.left_bumper)
                hardware.intakeMotor.setVelocity(-RobotUtility.FRONT_INTAKE_POWER * hardware.intakeMotorMaxTicks);
            else
                hardware.intakeMotor.setVelocity(0f);

            if(gamepad2.a)
                hardware.shootGateServo.setPosition(RobotUtility.gateBlockAngle);
            else
                hardware.shootGateServo.setPosition(RobotUtility.gateRestAngle);

            if(gamepad2.right_trigger_pressed)
                hardware.intakeStage2.setVelocity(RobotUtility.MIDDLE_INTAKE_POWER * hardware.intake2MotorMaxTicks);
            else if(gamepad2.right_bumper)
                hardware.intakeStage2.setVelocity(-RobotUtility.MIDDLE_INTAKE_POWER * hardware.intake2MotorMaxTicks);
            else{
                hardware.intakeStage2.setVelocity(0f);
            }

            telemetry.addLine("Servo: " +  hardware.shootGateServo.getPosition() + "@" +  hardware.shootGateServo.getDirection());
            telemetry.update();
        }
    }

    private void handleDrive() {
        double speedCoefficient = RobotUtility.DEFAULT_SPEED_COEF;

        if (gamepad1.left_bumper) {
            speedCoefficient = RobotUtility.SLOW_SPEED_COEF;
        } else if (gamepad1.right_bumper) {
            speedCoefficient = RobotUtility.FAST_SPEED_COEF;
        }

        OmniDriveController.DriveInput input = new OmniDriveController.DriveInput(
                gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                speedCoefficient
        );

        driveController.moveRobot(input);

    }
}
