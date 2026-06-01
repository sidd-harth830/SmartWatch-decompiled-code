package titan.core.products.reflex_3;

import android.bluetooth.BluetoothGattCharacteristic;
import com.titan.logger.LogEventKt;
import defpackage.fkj;
import defpackage.gpj;
import defpackage.t6a;
import java.util.UUID;
import kotlin.text.StringsKt;
import titan.bluetooth.CommandResponseState;
import titan.commons.CameraMode;
import titan.commons.CameraStatus;
import titan.commons.CommonKt;
import titan.commons.EventBusFactory;
import titan.commons.FindPhoneData;
import titan.commons.FindPhoneEvents;
import titan.commons.HandleCallReceiverData;
import titan.commons.HandleCallState;
import titan.commons.MusicReceiverData;
import titan.commons.MusicState;
import titan.commons.WatchFaceItemReceiver;
import titan.commons.WatchFaceTransferState;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCommand;
import titan.core.products.ResponseStatus;
import titan.core.products.TitanDevice;
import titan.core.products.WearableCommands;

/* JADX INFO: loaded from: classes7.dex */
public final class Reflex3 implements TitanDevice {

    @fkj
    private final String productKey;

    public Reflex3(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
    }

    private final void failedCommand(DataCommand r1) {
        if ((r1 instanceof R3BasicInfoCommand) == false) goto L7;
        ((R3BasicInfoCommand) r1).failed();
        return;
    L7:
        if ((r1 instanceof R3SupportedFeaturesCommand) == false) goto L11;
        ((R3SupportedFeaturesCommand) r1).failed();
        return;
    L11:
        if ((r1 instanceof R3ExtendedFeaturesCommand) == false) goto L15;
        ((R3ExtendedFeaturesCommand) r1).failed();
        return;
    L15:
        if ((r1 instanceof R3SetTimeCommand) == false) goto L19;
        ((R3SetTimeCommand) r1).failed();
        return;
    L19:
        if ((r1 instanceof R3StepsCommand) == false) goto L23;
        ((R3StepsCommand) r1).failed();
        return;
    L23:
        if ((r1 instanceof R3ActiveDataCountCommand) == false) goto L27;
        ((R3ActiveDataCountCommand) r1).failed();
        return;
    L27:
        if ((r1 instanceof R3StepsHistoryCommand) == false) goto L31;
        ((R3StepsHistoryCommand) r1).failed();
        return;
    L31:
        if ((r1 instanceof R3UserInfoCommand) == false) goto L35;
        ((R3UserInfoCommand) r1).failed();
        return;
    L35:
        if ((r1 instanceof R3UnitCommand) == false) goto L39;
        ((R3UnitCommand) r1).failed();
        return;
    L39:
        if ((r1 instanceof R3HeartRateMonitoringCommand) == false) goto L43;
        ((R3HeartRateMonitoringCommand) r1).failed();
        return;
    L43:
        if ((r1 instanceof R3HeartRateCommand) == false) goto L47;
        ((R3HeartRateCommand) r1).failed();
        return;
    L47:
        if ((r1 instanceof R3HeartRateHistoryCommand) == false) goto L51;
        ((R3HeartRateHistoryCommand) r1).failed();
        return;
    L51:
        if ((r1 instanceof R3SleepCommand) == false) goto L55;
        ((R3SleepCommand) r1).failed();
        return;
    L55:
        if ((r1 instanceof R3SleepHistoryCommand) == false) goto L59;
        ((R3SleepHistoryCommand) r1).failed();
        return;
    L59:
        if ((r1 instanceof R3BindCommand) == false) goto L63;
        ((R3BindCommand) r1).failed();
        return;
    L63:
        if ((r1 instanceof R3SetBindCode) == false) goto L67;
        ((R3SetBindCode) r1).failed();
        return;
    L67:
        if ((r1 instanceof R3StartSyncCommand) == false) goto L71;
        ((R3StartSyncCommand) r1).failed();
        return;
    L71:
        if ((r1 instanceof R3EndSyncCommand) == false) goto L75;
        ((R3EndSyncCommand) r1).failed();
        return;
    L75:
        if ((r1 instanceof R3StepGoalSettings) == false) goto L79;
        ((R3StepGoalSettings) r1).failed();
        return;
    L79:
        if ((r1 instanceof R3LiftWristToViewCommand) == false) goto L83;
        ((R3LiftWristToViewCommand) r1).failed();
        return;
    L83:
        if ((r1 instanceof R3SedentaryReminderCommand) == false) goto L87;
        ((R3SedentaryReminderCommand) r1).failed();
        return;
    L87:
        if ((r1 instanceof R3SleepGoalSettings) == false) goto L91;
        ((R3SleepGoalSettings) r1).failed();
        return;
    L91:
        if ((r1 instanceof R3SleepMonitorCommand) == false) goto L95;
        ((R3SleepMonitorCommand) r1).failed();
        return;
    L95:
        if ((r1 instanceof R3SetDNDCommand) == false) goto L99;
        ((R3SetDNDCommand) r1).failed();
        return;
    L99:
        if ((r1 instanceof R3GetDNDSettingsCommand) == false) goto L103;
        ((R3GetDNDSettingsCommand) r1).failed();
        return;
    L103:
        if ((r1 instanceof R3SetAlarmCommand) == false) goto L107;
        ((R3SetAlarmCommand) r1).failed();
        return;
    L107:
        if ((r1 instanceof R3FindPhoneCommand) == false) goto L111;
        ((R3FindPhoneCommand) r1).failed();
        return;
    L111:
        if ((r1 instanceof R3EnterOTAMode) == false) goto L115;
        ((R3EnterOTAMode) r1).failed();
        return;
    L115:
        if ((r1 instanceof R3GetTimeCommand) == false) goto L119;
        ((R3GetTimeCommand) r1).failed();
        return;
    L119:
        if ((r1 instanceof R3CameraCommand) == false) goto L123;
        ((R3CameraCommand) r1).failed();
        return;
    L123:
        if ((r1 instanceof R3MultiSportV3Command) == false) goto L127;
        ((R3MultiSportV3Command) r1).failed();
        return;
    L127:
        if ((r1 instanceof R3MessageReminderCommand) == false) goto L131;
        ((R3MessageReminderCommand) r1).failed();
        return;
    L131:
        if ((r1 instanceof R3CallNotificationCommand) == false) goto L135;
        ((R3CallNotificationCommand) r1).failed();
        return;
    L135:
        if ((r1 instanceof R3MusicCommand) == false) goto L139;
        ((R3MusicCommand) r1).failed();
        return;
    L139:
        if ((r1 instanceof R3FileTransferModeCommand) == false) goto L143;
        ((R3FileTransferModeCommand) r1).failed();
        return;
    L143:
        if ((r1 instanceof R3WatchCreateFaceCommand) == false) goto L147;
        ((R3WatchCreateFaceCommand) r1).failed();
        return;
    L147:
        if ((r1 instanceof R3WatchDeleteFaceCommand) == false) goto L151;
        ((R3WatchDeleteFaceCommand) r1).failed();
        return;
    L151:
        if ((r1 instanceof R3WatchEndTransferCommand) == false) goto L155;
        ((R3WatchEndTransferCommand) r1).failed();
        return;
    L155:
        if ((r1 instanceof R3WatchFaceTransmitCommand) == false) goto L159;
        ((R3WatchFaceTransmitCommand) r1).failed();
        return;
    L159:
        if ((r1 instanceof R3WatchPRNCommand) == false) goto L163;
        ((R3WatchPRNCommand) r1).failed();
        return;
    L163:
        if ((r1 instanceof R3WeatherForecastCommand) == false) goto L167;
        ((R3WeatherForecastCommand) r1).failed();
        return;
    L167:
        if ((r1 instanceof R3WeatherForecastSwitchCommand) == false) goto L171;
        ((R3WeatherForecastSwitchCommand) r1).failed();
        return;
    L171:
        if ((r1 instanceof R3CheckFastFileTransferStatusCommand) == false) goto L174;
        ((R3CheckFastFileTransferStatusCommand) r1).failed();
        return;
    }

    private final ResponseStatus processCommand(DataCommand r1, byte[] r2) {
        if ((r1 instanceof R3BasicInfoCommand) == false) goto L7;
        return ((R3BasicInfoCommand) r1).check(r2);
    L7:
        if ((r1 instanceof R3SupportedFeaturesCommand) == false) goto L11;
        return ((R3SupportedFeaturesCommand) r1).check(r2);
    L11:
        if ((r1 instanceof R3ExtendedFeaturesCommand) == false) goto L15;
        return ((R3ExtendedFeaturesCommand) r1).check(r2);
    L15:
        if ((r1 instanceof R3SetTimeCommand) == false) goto L19;
        return ((R3SetTimeCommand) r1).check(r2);
    L19:
        if ((r1 instanceof R3StepsCommand) == false) goto L23;
        return ((R3StepsCommand) r1).check(r2);
    L23:
        if ((r1 instanceof R3ActiveDataCountCommand) == false) goto L27;
        return ((R3ActiveDataCountCommand) r1).check(r2);
    L27:
        if ((r1 instanceof R3StepsHistoryCommand) == false) goto L31;
        return ((R3StepsHistoryCommand) r1).check(r2);
    L31:
        if ((r1 instanceof R3UserInfoCommand) == false) goto L35;
        return ((R3UserInfoCommand) r1).check(r2);
    L35:
        if ((r1 instanceof R3UnitCommand) == false) goto L39;
        return ((R3UnitCommand) r1).check(r2);
    L39:
        if ((r1 instanceof R3HeartRateMonitoringCommand) == false) goto L43;
        return ((R3HeartRateMonitoringCommand) r1).check(r2);
    L43:
        if ((r1 instanceof R3HeartRateCommand) == false) goto L47;
        return ((R3HeartRateCommand) r1).check(r2);
    L47:
        if ((r1 instanceof R3HeartRateHistoryCommand) == false) goto L51;
        return ((R3HeartRateHistoryCommand) r1).check(r2);
    L51:
        if ((r1 instanceof R3SleepCommand) == false) goto L55;
        return ((R3SleepCommand) r1).check(r2);
    L55:
        if ((r1 instanceof R3SleepHistoryCommand) == false) goto L59;
        return ((R3SleepHistoryCommand) r1).check(r2);
    L59:
        if ((r1 instanceof R3MultiSportActiveDataCountCommand) == false) goto L63;
        return ((R3MultiSportActiveDataCountCommand) r1).check(r2);
    L63:
        if ((r1 instanceof R3MultiSportCommand) == false) goto L67;
        return ((R3MultiSportCommand) r1).check(r2);
    L67:
        if ((r1 instanceof R3HeartRateIntervalSettingCommand) == false) goto L71;
        return ((R3HeartRateIntervalSettingCommand) r1).check(r2);
    L71:
        if ((r1 instanceof R3BindCommand) == false) goto L75;
        return ((R3BindCommand) r1).check(r2);
    L75:
        if ((r1 instanceof R3SetBindCode) == false) goto L79;
        return ((R3SetBindCode) r1).check(r2);
    L79:
        if ((r1 instanceof R3StartSyncCommand) == false) goto L83;
        return ((R3StartSyncCommand) r1).check(r2);
    L83:
        if ((r1 instanceof R3EndSyncCommand) == false) goto L87;
        return ((R3EndSyncCommand) r1).check(r2);
    L87:
        if ((r1 instanceof R3StepGoalSettings) == false) goto L91;
        return ((R3StepGoalSettings) r1).check(r2);
    L91:
        if ((r1 instanceof R3LiftWristToViewCommand) == false) goto L95;
        return ((R3LiftWristToViewCommand) r1).check(r2);
    L95:
        if ((r1 instanceof R3SedentaryReminderCommand) == false) goto L99;
        return ((R3SedentaryReminderCommand) r1).check(r2);
    L99:
        if ((r1 instanceof R3SleepGoalSettings) == false) goto L103;
        return ((R3SleepGoalSettings) r1).check(r2);
    L103:
        if ((r1 instanceof R3SleepMonitorCommand) == false) goto L107;
        return ((R3SleepMonitorCommand) r1).check(r2);
    L107:
        if ((r1 instanceof R3SetDNDCommand) == false) goto L111;
        return ((R3SetDNDCommand) r1).check(r2);
    L111:
        if ((r1 instanceof R3GetDNDSettingsCommand) == false) goto L115;
        return ((R3GetDNDSettingsCommand) r1).check(r2);
    L115:
        if ((r1 instanceof R3SetAlarmCommand) == false) goto L119;
        return ((R3SetAlarmCommand) r1).check(r2);
    L119:
        if ((r1 instanceof R3FindPhoneCommand) == false) goto L123;
        return ((R3FindPhoneCommand) r1).check(r2);
    L123:
        if ((r1 instanceof R3EnterOTAMode) == false) goto L127;
        return ((R3EnterOTAMode) r1).check(r2);
    L127:
        if ((r1 instanceof R3GetTimeCommand) == false) goto L131;
        return ((R3GetTimeCommand) r1).check(r2);
    L131:
        if ((r1 instanceof R3CameraCommand) == false) goto L135;
        return ((R3CameraCommand) r1).check(r2);
    L135:
        if ((r1 instanceof R3MultiSportV3Command) == false) goto L139;
        return ((R3MultiSportV3Command) r1).check(r2);
    L139:
        if ((r1 instanceof R3MessageReminderCommand) == false) goto L143;
        return ((R3MessageReminderCommand) r1).check(r2);
    L143:
        if ((r1 instanceof R3CallNotificationCommand) == false) goto L147;
        return ((R3CallNotificationCommand) r1).check(r2);
    L147:
        if ((r1 instanceof R3MusicCommand) == false) goto L151;
        return ((R3MusicCommand) r1).check(r2);
    L151:
        if ((r1 instanceof R3FileTransferModeCommand) == false) goto L155;
        return ((R3FileTransferModeCommand) r1).check(r2);
    L155:
        if ((r1 instanceof R3WatchCreateFaceCommand) == false) goto L159;
        return ((R3WatchCreateFaceCommand) r1).check(r2);
    L159:
        if ((r1 instanceof R3WatchDeleteFaceCommand) == false) goto L163;
        return ((R3WatchDeleteFaceCommand) r1).check(r2);
    L163:
        if ((r1 instanceof R3WatchEndTransferCommand) == false) goto L167;
        return ((R3WatchEndTransferCommand) r1).check(r2);
    L167:
        if ((r1 instanceof R3WatchFaceTransmitCommand) == false) goto L171;
        return ((R3WatchFaceTransmitCommand) r1).check(r2);
    L171:
        if ((r1 instanceof R3WatchPRNCommand) == false) goto L175;
        return ((R3WatchPRNCommand) r1).check(r2);
    L175:
        if ((r1 instanceof R3WeatherForecastCommand) == false) goto L179;
        return ((R3WeatherForecastCommand) r1).check(r2);
    L179:
        if ((r1 instanceof R3WeatherForecastSwitchCommand) == false) goto L183;
        return ((R3WeatherForecastSwitchCommand) r1).check(r2);
    L183:
        if ((r1 instanceof R3CheckFastFileTransferStatusCommand) == false) goto L187;
        return ((R3CheckFastFileTransferStatusCommand) r1).check(r2);
    L187:
        return ResponseStatus.INCOMPATIBLE;
    }

    @Override // titan.core.products.TitanDevice
    @fkj
    public CommandResponseState dataReceived(@fkj byte[] r9, @fkj BluetoothGattCharacteristic r10, int r11, boolean r12, @gpj UUID r13) {
        r9.getClass();
        r10.getClass();
        WearableCommands r112 = CommManagerKt.getCommands(this.productKey);
        if (r13 == null) goto L14;
        DataCommand r0 = r112.get(r13);
        if (r0 == null) goto L14;
        ResponseStatus r02 = processCommand(r0, r9);
        if (r02 != ResponseStatus.INCOMPLETE) goto L11;
        return CommandResponseState.INCOMPLETE;
    L11:
        if (r02 == ResponseStatus.COMPLETED) goto L13;
    L15:
        if (r02 == null) goto L23;
        if (r02 == ResponseStatus.INCOMPATIBLE) goto L23;
        if (r02 == ResponseStatus.ITEM_MISSED) goto L23;
        if (r13 == null) goto L23;
        r112.remove(r13);
    L60:
        return CommandResponseState.INCOMPATIBLE;
    L23:
        if (StringsKt.equals(r10.getUuid().toString(), "00000af7-0000-1000-8000-00805f9b34fb", true) == false) goto L60;
        ResponseStatus r102 = new R3FindPhoneCommand(this.productKey).checkEventControl(r9);
        ResponseStatus r113 = ResponseStatus.COMPLETED;
        if (r102 != r113) goto L40;
        if (r9.length > 2) goto L29;
    L32:
        FindPhoneEvents r103 = FindPhoneEvents.STOP;
    L31:
        FindPhoneEvents r2 = r103;
        int r104 = r9.length;
        String r1 = this.productKey;
        if (r104 <= 3) goto L36;
        FindPhoneData r105 = new FindPhoneData(r1, r2, CommonKt.asInt(r9[3]));
    L37:
        EventBusFactory.INSTANCE.getEventBus().d(r105);
        return CommandResponseState.INCOMPATIBLE;
    L36:
        r105 = new FindPhoneData(r1, r2, 0, 4, null);
        goto L37
    L29:
        if (CommonKt.asInt(r9[2]) != 0) goto L32;
        r103 = FindPhoneEvents.START;
        goto L31
    L40:
        if (new R3WatchFaceTransmitCommand(this.productKey).checkPNRCommand(r9) != r113) goto L44;
        t6a r106 = EventBusFactory.INSTANCE.getEventBus();
        String r8 = this.productKey;
        r106.d(new WatchFaceItemReceiver(r8, WatchFaceTransferState.RECEIVED_SEND_NEXT_PACKET, new R3WatchFaceTransmitCommand(r8).getCheckCode(r9)));
        return CommandResponseState.INCOMPATIBLE;
    L44:
        if (new R3WatchEndTransferCommand(this.productKey).checkEventCommand(r9) != r113) goto L48;
        t6a r107 = EventBusFactory.INSTANCE.getEventBus();
        String r14 = this.productKey;
        r107.d(new WatchFaceItemReceiver(r14, new R3WatchEndTransferCommand(r14).getEventCommand(r9), null, 4, null));
        return CommandResponseState.INCOMPATIBLE;
    L48:
        if (new R3CameraCommand(this.productKey).checkEventControl(r9) != r113) goto L52;
        CameraMode.Companion r108 = CameraMode.Companion;
        LogEventKt.coreLogger$default("Camera Command: " + r108.getNewCameraModeForReflex3(CommonKt.asInt(r9[2])).name(), null, false, 6, null);
        EventBusFactory.INSTANCE.getEventBus().d(new CameraStatus(this.productKey, r108.getNewCameraModeForReflex3(CommonKt.asInt(r9[2]))));
        return CommandResponseState.INCOMPATIBLE;
    L52:
        if (new R3MusicEventControlCommand().checkEventControl(r9) != r113) goto L56;
        MusicState.Companion r109 = MusicState.Companion;
        LogEventKt.coreLogger$default("Music Command :" + r109.getMusicModeForReflex3(CommonKt.asInt(r9[2])).name(), null, false, 6, null);
        EventBusFactory.INSTANCE.getEventBus().d(new MusicReceiverData(this.productKey, r109.getMusicModeForReflex3(CommonKt.asInt(r9[2])), 0, 4, null));
        return CommandResponseState.INCOMPATIBLE;
    L56:
        if (new R3CallNotificationCommand(this.productKey).checkEventControl(r9) != r113) goto L60;
        HandleCallState.Companion r1010 = HandleCallState.Companion;
        LogEventKt.coreLogger$default("Call End Command :" + r1010.getCallStateForReflex3(CommonKt.asInt(r9[2])), null, false, 6, null);
        EventBusFactory.INSTANCE.getEventBus().d(new HandleCallReceiverData(this.productKey, r1010.getCallStateForReflex3(CommonKt.asInt(r9[2])), 0, null, null, 28, null));
        return CommandResponseState.INCOMPATIBLE;
    L13:
        return CommandResponseState.COMPLETED;
    L14:
        r02 = null;
        goto L15
    }

    @Override // titan.core.products.TitanDevice
    public void executed(@gpj UUID r1) {
    }

    @Override // titan.core.products.TitanDevice
    public void failed(@gpj UUID r2) {
        if (r2 == null) goto L7;
        DataCommand r22 = CommManagerKt.getCommands(this.productKey).get(r2);
        if (r22 == null) goto L8;
        failedCommand(r22);
        return;
    L8:
        return;
    }
}