package titan.core.products.reflex_3;

import android.content.Context;
import android.graphics.Bitmap;
import android.service.notification.StatusBarNotification;
import com.titan.logger.LogEventKt;
import com.titan.sdkcommons.DataCallback;
import com.titan.sdkcommons.Response;
import com.titan.sdkcommons.models.generalcommands.CoreUserInfo;
import com.titan.sdkcommons.models.goals.CoreGoalData;
import com.titan.sdkcommons.models.ota.FirmwareInfo;
import com.titan.sdkcommons.models.ota.OtaUpdateStatus;
import com.titan.sdkcommons.models.watchsettings.SetCommandStatus;
import com.titan.sdkcommons.weather.models.WeatherDTO;
import defpackage.fkj;
import defpackage.gjo;
import defpackage.gpj;
import defpackage.h5x;
import defpackage.hjo;
import defpackage.kkw;
import defpackage.tdc;
import defpackage.ujk;
import defpackage.wxo;
import defpackage.ybx;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import titan.commons.AGPSDataStatus;
import titan.commons.AiVoiceFeatureConfig;
import titan.commons.AutoDetection;
import titan.commons.AutoHealthMonitor;
import titan.commons.AutoHeartRate;
import titan.commons.AutoHrv;
import titan.commons.AutoSleep;
import titan.commons.AutoSportReminder;
import titan.commons.AutoTemperatureSetting;
import titan.commons.CameraMode;
import titan.commons.CommonKt;
import titan.commons.ContactLite;
import titan.commons.CoreAiInsights;
import titan.commons.CoreAiInsightsRetrieve;
import titan.commons.CoreAlarmSet;
import titan.commons.CoreBloodPressure;
import titan.commons.CoreDND;
import titan.commons.CoreECard;
import titan.commons.CoreGPS;
import titan.commons.CoreGoal;
import titan.commons.CoreHeartRate;
import titan.commons.CoreLiftWristToView;
import titan.commons.CoreMultiSport;
import titan.commons.CoreRouteTransfer;
import titan.commons.CoreSleep;
import titan.commons.CoreSp02;
import titan.commons.CoreSteps;
import titan.commons.CoreStress;
import titan.commons.CoreTemperature;
import titan.commons.CoreTrainingLoad;
import titan.commons.CourseModel;
import titan.commons.DefaultMultiSportsInfo;
import titan.commons.DeviceBtStateInfo;
import titan.commons.DeviceConfig;
import titan.commons.DeviceInfo;
import titan.commons.DrinkLog;
import titan.commons.EAMacAddress;
import titan.commons.ECard;
import titan.commons.EditSportItem;
import titan.commons.EventReminder;
import titan.commons.FavouriteContact;
import titan.commons.FavouriteContactsConfig;
import titan.commons.HFCommandType;
import titan.commons.HandWashReminder;
import titan.commons.HighHeartRate;
import titan.commons.HighHeartRateCommonModel;
import titan.commons.HighTemperatureSetting;
import titan.commons.HydrationData;
import titan.commons.HydrationReminder;
import titan.commons.IDONotificationIconAndData;
import titan.commons.IDOWatchScreenInfo;
import titan.commons.ITHealthSettings;
import titan.commons.LocationData;
import titan.commons.MoodAndStressInfo;
import titan.commons.MyCycle;
import titan.commons.OTAConfigForUI;
import titan.commons.RunningTrainingPlanInfo;
import titan.commons.SOSContact;
import titan.commons.SedentaryReminder;
import titan.commons.Spo2Setting;
import titan.commons.StressAndMoodSetting;
import titan.commons.StressSetting;
import titan.commons.SwitchType;
import titan.commons.TodoTaskCommon;
import titan.commons.UserInfo;
import titan.commons.WearableProduct;
import titan.commons.WorldClock;
import titan.commons.WorldClockItem;
import titan.commons.WristSelection;
import titan.commons.sdk.ActivityDataResult;
import titan.commons.sdk.AutoHealthSettings;
import titan.commons.sdk.FeatureCommands;
import titan.commons.sdk.HealthDataSync;
import titan.commons.sdk.SDKCommandInterface;
import titan.commons.sdk.SDKCommandInterfaceKt;
import titan.commons.sdk.goals.Goals;
import titan.core.products.reflex_3.commandsimpl.Reflex3AutoHealthImpl;
import titan.core.products.reflex_3.commandsimpl.Reflex3GoalsImpl;
import titan.core.products.reflex_3.settings.common.Reflex3SetDNDCommand;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nReflex3CommandsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Reflex3CommandsImpl.kt\ntitan/core/products/reflex_3/Reflex3CommandsImpl\n+ 2 Common.kt\ntitan/commons/CommonKt\n*L\n1#1,45:1\n138#2:46\n*S KotlinDebug\n*F\n+ 1 Reflex3CommandsImpl.kt\ntitan/core/products/reflex_3/Reflex3CommandsImpl\n*L\n41#1:46\n*E\n"})
public final class Reflex3CommandsImpl implements SDKCommandInterface, Goals, AutoHealthSettings {
    private final /* synthetic */ Reflex3GoalsImpl $$delegate_0;
    private final /* synthetic */ Reflex3AutoHealthImpl $$delegate_1;

    public Reflex3CommandsImpl() {
        this.$$delegate_0 = new Reflex3GoalsImpl();
        this.$$delegate_1 = new Reflex3AutoHealthImpl();
    }

    public static Unit a(CoreDND r9, DataCallback r10) {
        r10.getClass();
        CoreDND r0 = new CoreDND(r9.isOn(), new Pair(r9.getStart().getFirst(), r9.getStart().getSecond()), new Pair(r9.getEnd().getFirst(), r9.getEnd().getSecond()), true, true, null, 32, null);
        LogEventKt.coreLogger$default("Reflex3CommandsImpl setDNDSettings dnd = " + CommonKt.getGson().toJson(r0), null, false, 6, null);
        new Reflex3SetDNDCommand(r0, r10, CommonKt.getSelectedProductKey());
        return Unit.INSTANCE;
    }

    public static Unit b(String r4, DataCallback r5) {
        r5.getClass();
        LogEventKt.coreLogger$default("Reflex3CommandsImpl setDeviceTime", null, false, 6, null);
        new titan.core.products.reflex_3.settings.common.R3SetTimeCommand(r5, r4);
        return Unit.INSTANCE;
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object camNotification(@fkj Continuation<? super Response<Boolean>> r1) {
        return tdc.a(this, r1);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object cameraEnterAndExitAcknowledgement(@fkj CameraMode r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return tdc.b(this, r1, r2);
    }

    @Override // titan.commons.sdk.Ota
    @gpj
    public /* bridge */ Object checkFirmwareVersionInfo(@fkj String r1, @fkj Continuation<? super Response<FirmwareInfo>> r2) {
        return ujk.a(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object checkForAgpsUpdate(@gpj WearableProduct r1, float r2, @gpj Date r3, @gpj Date r4, @fkj Continuation<? super Response<Boolean>> r5) {
        return FeatureCommands.CC.a(this, r1, r2, r3, r4, r5);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object clearFavoriteContacts(@fkj Continuation<? super Response<Object>> r1) {
        return h5x.a(this, r1);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object deleteAlarm(@fkj String r1, @fkj CoreAlarmSet r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return wxo.a(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object deleteECard(@fkj ArrayList<Integer> r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.b(this, r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object deleteEventReminder(@fkj ArrayList<EventReminder> r1, @fkj Continuation<? super Response<Object>> r2) {
        return wxo.b(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object deleteExistingCourses(@fkj Continuation<? super Response<Boolean>> r1) {
        return FeatureCommands.CC.c(this, r1);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object deleteExistingRoutes(@fkj Continuation<? super Response<Boolean>> r1) {
        return FeatureCommands.CC.d(this, r1);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object eCardCount(@fkj Continuation<? super Response<CoreECard>> r1) {
        return FeatureCommands.CC.e(this, r1);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object editEventReminder(@fkj EventReminder r1, @fkj Continuation<? super Response<Object>> r2) {
        return wxo.c(this, r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object enableAutoMoodAndStress(boolean r1, @fkj String r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.enableAutoMoodAndStress(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object enableAutoMoodAndStressAlgo(@fkj String r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_1.enableAutoMoodAndStressAlgo(r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object enableBtDeviceInWatch(boolean r1, @gpj CoreDND r2, @fkj Continuation<? super Response<EAMacAddress>> r3) {
        return h5x.b(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object enableCamera(boolean r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.c(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object enableMusic(boolean r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.d(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object enableNotification(boolean r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.e(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object enableQuickReply(@fkj String r1, boolean r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return FeatureCommands.CC.f(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object enableSwitches(@fkj String r1, @fkj ArrayList<SwitchType> r2, boolean r3, @fkj Continuation<? super Response<Boolean>> r4) {
        return h5x.f(this, r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.WeatherSettings
    @gpj
    public /* bridge */ Object enableWeather(@fkj String r1, boolean r2, boolean r3, @fkj Continuation<? super Response<Boolean>> r4) {
        return ybx.a(this, r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getActivityData(@fkj List<? extends Date> r1, boolean r2, @fkj Continuation<? super Flow<? extends Response<ActivityDataResult>>> r3) {
        return HealthDataSync.CC.a(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @fkj
    public /* bridge */ Response<File> getAgpsFile(@fkj Context r1) {
        return FeatureCommands.CC.g(this, r1);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object getAiInsightsCommand(@fkj CoreAiInsightsRetrieve r1, @fkj Continuation<? super Response<List<CoreAiInsights>>> r2) {
        return FeatureCommands.CC.h(this, r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object getAlarmByPosition(@fkj String r1, int r2, @fkj Continuation<? super Response<CoreAlarmSet>> r3) {
        return wxo.d(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object getAlarms(@fkj String r1, @fkj Continuation<? super Response<CoreAlarmSet>> r2) {
        return wxo.e(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getAllHealthData(@fkj Continuation<? super Response<Boolean>> r1) {
        return HealthDataSync.CC.b(this, r1);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getAllOnHandMeasureInfo(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<List<Triple<ArrayList<CoreSp02>, ArrayList<CoreHeartRate>, ArrayList<CoreStress>>>>> r2) {
        return HealthDataSync.CC.c(this, r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object getAutoHealthSettings(@fkj String r1, @fkj HFCommandType r2, @fkj Continuation<? super Response<ITHealthSettings>> r3) {
        return this.$$delegate_1.getAutoHealthSettings(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object getAutoSleep(@fkj String r1, @fkj Continuation<? super Response<AutoSleep>> r2) {
        return this.$$delegate_1.getAutoSleep(r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object getAutoStressLogs(@fkj String r1, @fkj Continuation<? super Response<File>> r2) {
        return this.$$delegate_1.getAutoStressLogs(r1, r2);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object getBatteryInfo(@fkj Continuation<? super Response<DeviceInfo>> r1) {
        return tdc.c(this, r1);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getBloodPressureData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreBloodPressure>>> r2) {
        return HealthDataSync.CC.d(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object getBtDeviceStatus(@fkj Continuation<? super Response<DeviceBtStateInfo>> r1) {
        return h5x.g(this, r1);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object getCameraState(@fkj Continuation<? super Response<Boolean>> r1) {
        return tdc.d(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object getDNDSettings(@fkj String r1, @fkj Continuation<? super Response<CoreDND>> r2) {
        return h5x.h(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getDefaultSports(@fkj Continuation<? super Response<DefaultMultiSportsInfo>> r1) {
        return HealthDataSync.CC.e(this, r1);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object getDeviceInfo(@fkj Continuation<? super Response<DeviceInfo>> r1) {
        return tdc.e(this, r1);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object getEventReminders(@fkj Continuation<? super Response<Object>> r1) {
        return wxo.f(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object getFavouriteContactsConfig(@fkj Continuation<? super Response<FavouriteContactsConfig>> r1) {
        return h5x.i(this, r1);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getGPSData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreGPS>>> r2) {
        return HealthDataSync.CC.f(this, r1, r2);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object getGoals(@fkj Continuation<? super Response<CoreGoalData>> r1) {
        return this.$$delegate_0.getGoals(r1);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getHRData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreHeartRate>>> r2) {
        return HealthDataSync.CC.g(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getHeartRateData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreHeartRate>>> r2) {
        return HealthDataSync.CC.h(this, r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object getHighHeartRate(@fkj String r1, @fkj Continuation<? super Response<HighHeartRate>> r2) {
        return this.$$delegate_1.getHighHeartRate(r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object getHydrationSetting(@fkj String r1, @fkj Continuation<? super Response<HydrationReminder>> r2) {
        return this.$$delegate_1.getHydrationSetting(r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object getLiftToView(@fkj String r1, @fkj Continuation<? super Response<CoreLiftWristToView>> r2) {
        return h5x.j(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object getLiftWristToView(@fkj String r1, @fkj Continuation<? super Response<CoreLiftWristToView>> r2) {
        return h5x.k(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getMoodAlgoStatus(@fkj String r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return HealthDataSync.CC.i(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getMoodAndStressInfo(@fkj String r1, @fkj Continuation<? super Response<ArrayList<MoodAndStressInfo>>> r2) {
        return HealthDataSync.CC.j(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getMultiSport(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<List<CoreMultiSport>>> r2) {
        return HealthDataSync.CC.k(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getMultiSportData(@fkj Continuation<? super Flow<? extends Response<ActivityDataResult>>> r1) {
        return HealthDataSync.CC.l(this, r1);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getMultiSportDetails(@fkj CoreMultiSport r1, @fkj Continuation<? super Response<ArrayList<CoreMultiSport>>> r2) {
        return HealthDataSync.CC.m(this, r1, r2);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object getMultiSportsList(@fkj Continuation<? super Response<Object>> r1) {
        return kkw.a(this, r1);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object getMyCycle(@fkj String r1, @fkj Continuation<? super Response<MyCycle>> r2) {
        return kkw.b(this, r1, r2);
    }

    @Override // titan.commons.sdk.Ota
    @gpj
    public /* bridge */ Object getOTAConfigForUiCommand(@fkj Context r1, @fkj Continuation<? super Response<Pair<DeviceConfig, OTAConfigForUI>>> r2) {
        return ujk.b(this, r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object getSedentary(@fkj String r1, @fkj Continuation<? super Response<SedentaryReminder>> r2) {
        return wxo.g(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getSleepData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreSleep>>> r2) {
        return HealthDataSync.CC.n(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object getSmartHydrationData(@fkj Continuation<? super Response<ArrayList<HydrationData>>> r1) {
        return FeatureCommands.CC.i(this, r1);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getSpO2Data(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreSp02>>> r2) {
        return HealthDataSync.CC.o(this, r1, r2);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object getStandGoal(@fkj Continuation<? super Response<Integer>> r1) {
        return this.$$delegate_0.getStandGoal(r1);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getStepsData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreSteps>>> r2) {
        return HealthDataSync.CC.p(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getStressData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreStress>>> r2) {
        return HealthDataSync.CC.q(this, r1, r2);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object getSystemLogs(@fkj String r1, @fkj Continuation<? super Response<File>> r2) {
        return kkw.c(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object getTemperatureData(@fkj List<? extends Date> r1, @fkj Continuation<? super Response<ArrayList<CoreTemperature>>> r2) {
        return HealthDataSync.CC.r(this, r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object getTodoListTasks(@fkj Continuation<? super Response<List<TodoTaskCommon>>> r1) {
        return wxo.h(this, r1);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object getTrainingLoadFromWatch(@fkj Continuation<? super Response<List<CoreTrainingLoad>>> r1) {
        return FeatureCommands.CC.j(this, r1);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @fkj
    public /* bridge */ Response<String> getUnzippedAgpsPath(@fkj Context r1) {
        return FeatureCommands.CC.k(this, r1);
    }

    @Override // titan.commons.sdk.Ota
    @gpj
    public /* bridge */ Object getWatchBatteryPercent(@fkj Continuation<? super Response<Integer>> r1) {
        return ujk.c(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object getWatchScreenInfo(@fkj Continuation<? super Response<IDOWatchScreenInfo>> r1) {
        return h5x.l(this, r1);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object is24HourFormat(@fkj Continuation<? super Response<Boolean>> r1) {
        return tdc.f(this, r1);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object queryRunningTrainingPlanData(@fkj Continuation<? super Response<RunningTrainingPlanInfo>> r1) {
        return FeatureCommands.CC.l(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object removePassCode(@fkj Continuation<? super Response<Boolean>> r1) {
        return h5x.m(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object resetWatch(@fkj String r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.n(this, r1, r2);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object sendCameraPermission(boolean r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return tdc.g(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object sendECards(@fkj List<ECard> r1, @fkj Continuation<? super Flow<? extends Response<Integer>>> r2) {
        return FeatureCommands.CC.m(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object sendECardsSingleResponse(@fkj List<ECard> r1, @fkj Continuation<? super Response<Integer>> r2) {
        return FeatureCommands.CC.n(this, r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object sendNotification(@fkj Context r1, @fkj IDONotificationIconAndData r2, @gpj StatusBarNotification r3, @fkj Continuation<? super Response<Object>> r4) {
        return wxo.i(this, r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object sendRunningTrainingPlanData(@fkj RunningTrainingPlanInfo r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.o(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @fkj
    public /* bridge */ Flow<Response<AGPSDataStatus>> setAGPS(@fkj Context r1, @fkj String r2, @gpj LocationData r3, @gpj String r4) {
        return FeatureCommands.CC.p(this, r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setActiveHourGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, @fkj Continuation<? super Response<Boolean>> r4) {
        return this.$$delegate_0.setActiveHourGoal(r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setActiveTimeGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, boolean r4, @fkj Continuation<? super Response<Boolean>> r5) {
        return this.$$delegate_0.setActiveTimeGoal(r1, r2, r3, r4, r5);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object setAiVoiceConfig(@fkj AiVoiceFeatureConfig r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.q(this, r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object setAlarm(@fkj CoreAlarmSet r1, @fkj String r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return wxo.j(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoDetectMultiSport(@fkj String r1, @fkj AutoDetection r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoDetectMultiSport(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoHRV(@fkj String r1, @fkj AutoHrv r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoHRV(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoHealthMonitor(@fkj String r1, @fkj AutoHealthMonitor r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoHealthMonitor(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoHeartRate(@fkj String r1, @fkj AutoHeartRate r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoHeartRate(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoSleep(@fkj String r1, @fkj AutoSleep r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoSleep(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoSpo2(@fkj Spo2Setting r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_1.setAutoSpo2(r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object setAutoSportReminder(@fkj AutoSportReminder r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return wxo.k(this, r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoStress(@fkj String r1, @fkj StressSetting r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoStress(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoStressAndMood(@fkj String r1, @fkj StressAndMoodSetting r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoStressAndMood(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoStressLogs(boolean r1, @fkj String r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoStressLogs(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setAutoTemperature(@fkj String r1, @fkj AutoTemperatureSetting r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setAutoTemperature(r1, r2, r3);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object setBodyEnergy(@fkj Continuation<? super Response<Boolean>> r1) {
        return HealthDataSync.CC.s(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setBtCallingSwitch(@fkj Continuation<? super Response<Boolean>> r1) {
        return h5x.o(this, r1);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setCalorieGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, boolean r4, @fkj Continuation<? super Response<Boolean>> r5) {
        return this.$$delegate_0.setCalorieGoal(r1, r2, r3, r4, r5);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object setCameraExitMode(@fkj CameraMode r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return tdc.h(this, r1, r2);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object setCameraMode(@fkj CameraMode r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return tdc.i(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public Object setDNDSettings(@fkj String r1, @fkj final CoreDND r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return SDKCommandInterfaceKt.executeWithCallback(new hjo(r2), r3);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public Object setDeviceTime(@fkj final String r1, boolean r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return SDKCommandInterfaceKt.executeWithCallback(new gjo(r1), r3);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setDistanceGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, boolean r4, @fkj Continuation<? super Response<Boolean>> r5) {
        return this.$$delegate_0.setDistanceGoal(r1, r2, r3, r4, r5);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object setEventReminder(@fkj ArrayList<EventReminder> r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return wxo.l(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setFindPhone(@fkj String r1, boolean r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return h5x.q(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setFindYourWatch(@fkj String r1, boolean r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return h5x.r(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setGoals(@fkj CoreGoalData r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_0.setGoals(r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object setGpsHotParamValues(@fkj LocationData r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.r(this, r1, r2);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object setHandWashReminder(@fkj String r1, @fkj HandWashReminder r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return wxo.m(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setHighHeartRate(@fkj HighHeartRate r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_1.setHighHeartRate(r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setHighMultiSportHR(@fkj HighHeartRate r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_1.setHighMultiSportHR(r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setHighStress(@fkj String r1, @fkj StressSetting r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setHighStress(r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setHighTemperature(@fkj HighTemperatureSetting r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_1.setHighTemperature(r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setHydrationSetting(@fkj String r1, @fkj HydrationReminder r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return this.$$delegate_1.setHydrationSetting(r1, r2, r3);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setIntensityGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, @fkj Continuation<? super Response<Boolean>> r4) {
        return this.$$delegate_0.setIntensityGoal(r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setLanguage(@fkj String r1, @fkj Continuation<? super Response<Object>> r2) {
        return h5x.s(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setLiftWristToView(@fkj String r1, @fkj CoreLiftWristToView r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return h5x.t(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setLowSpo2(@fkj Spo2Setting r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_1.setLowSpo2(r1, r2);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setMultiSportGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, @fkj Continuation<? super Response<Boolean>> r4) {
        return this.$$delegate_0.setMultiSportGoal(r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object setMultiSports(@fkj List<EditSportItem> r1, @fkj Continuation<? super Response<Object>> r2) {
        return kkw.d(this, r1, r2);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object setMyCycle(@fkj String r1, @fkj MyCycle r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return kkw.e(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setPassCode(@fkj String r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.u(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setPhoneOS(@fkj String r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.v(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object setQuickReplyMessages(@fkj ArrayList<String> r1, @gpj ArrayList<String> r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return FeatureCommands.CC.s(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object setQuickReplyNotification(@fkj List<String> r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.t(this, r1, r2);
    }

    @Override // titan.commons.sdk.HealthDataSync
    @gpj
    public /* bridge */ Object setRespiratoryRate(@fkj Continuation<? super Response<Boolean>> r1) {
        return HealthDataSync.CC.t(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setSOSContacts(@fkj String r1, @fkj List<SOSContact> r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return h5x.w(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setScreenTime(@fkj String r1, int r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return h5x.x(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.Reminders
    @gpj
    public /* bridge */ Object setSedentary(@fkj String r1, @fkj SedentaryReminder r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return wxo.n(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setSleepGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, boolean r4, boolean r5, @fkj Continuation<? super Response<Boolean>> r6) {
        return this.$$delegate_0.setSleepGoal(r1, r2, r3, r4, r5, r6);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object setSmartHydrationAssistantListToWatch(@fkj List<DrinkLog> r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.u(this, r1, r2);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setStepGoal(@fkj String r1, @fkj CoreGoalData r2, boolean r3, boolean r4, boolean r5, @fkj Continuation<? super Response<Boolean>> r6) {
        return this.$$delegate_0.setStepGoal(r1, r2, r3, r4, r5, r6);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object setSystemLogs(boolean r1, @fkj String r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return kkw.f(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object setUnitAndHour(@fkj UserInfo.RWSUnitHourInfo r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return kkw.g(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setUnitHour(@fkj String r1, @fkj CoreUserInfo r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return h5x.y(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object setUserInfo(@fkj String r1, @fkj CoreUserInfo r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return kkw.i(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object setVoiceAssistant(@fkj Continuation<? super Response<Boolean>> r1) {
        return FeatureCommands.CC.v(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setVolume(int r1, int r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return h5x.z(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object setWatchUnitHour(@fkj CoreUserInfo r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return tdc.k(this, r1, r2);
    }

    @Override // titan.commons.sdk.WeatherSettings
    @gpj
    public /* bridge */ Object setWeatherInfo(@fkj String r1, @fkj WeatherDTO r2, boolean r3, boolean r4, boolean r5, @fkj Continuation<? super Response<Boolean>> r6) {
        return ybx.b(this, r1, r2, r3, r4, r5, r6);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setWorldClock(@fkj List<WorldClock> r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.A(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object setWorldClockByPosition(int r1, @fkj WorldClockItem r2, @fkj Continuation<? super Response<Object>> r3) {
        return h5x.B(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object setWristSelection(@fkj String r1, @fkj WristSelection r2, @fkj Continuation<? super Response<Boolean>> r3) {
        return kkw.j(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object sortECards(@fkj List<ECard> r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.w(this, r1, r2);
    }

    @Override // titan.commons.sdk.Ota
    @gpj
    public /* bridge */ Object startOTAProcess(@fkj String r1, @fkj Continuation<? super Flow<? extends Response<OtaUpdateStatus>>> r2) {
        return ujk.d(this, r1, r2);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object startRunningTrainingPlanData(@fkj RunningTrainingPlanInfo r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return FeatureCommands.CC.x(this, r1, r2);
    }

    @Override // titan.commons.sdk.GeneralCommands
    @gpj
    public /* bridge */ Object startSync(@fkj Continuation<? super Response<Boolean>> r1) {
        return tdc.l(this, r1);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object stopFileTransfer(@fkj Continuation<? super Response<Boolean>> r1) {
        return FeatureCommands.CC.y(this, r1);
    }

    @Override // titan.commons.sdk.WatchSettings
    @gpj
    public /* bridge */ Object syncContacts(@fkj List<ContactLite> r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return h5x.C(this, r1, r2);
    }

    @Override // titan.commons.sdk.WatchSettings
    @fkj
    public /* bridge */ Flow<Response<SetCommandStatus>> syncFavoriteContacts(@fkj String r1, @fkj List<FavouriteContact> r2, @gpj ArrayList<Bitmap> r3, @gpj FavouriteContactsConfig r4) {
        return h5x.D(this, r1, r2, r3, r4);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object transferOfflineGpxFile(@fkj Context r1, @fkj CoreRouteTransfer r2, @fkj Continuation<? super Flow<? extends Response<Pair<Boolean, Long>>>> r3) {
        return FeatureCommands.CC.z(this, r1, r2, r3);
    }

    @Override // titan.commons.sdk.FeatureCommands
    @gpj
    public /* bridge */ Object uploadCoursesToWatch(@fkj List<CourseModel> r1, @fkj Continuation<? super Response<List<Integer>>> r2) {
        return FeatureCommands.CC.A(this, r1, r2);
    }

    @Override // titan.commons.sdk.goals.Goals
    @gpj
    public Object setGoals(@fkj CoreGoal r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_0.setGoals(r1, r2);
    }

    @Override // titan.commons.sdk.AutoHealthSettings
    @gpj
    public Object setHighHeartRate(@fkj HighHeartRateCommonModel r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return this.$$delegate_1.setHighHeartRate(r1, r2);
    }

    @Override // titan.commons.sdk.UserSettings
    @gpj
    public /* bridge */ Object setUnitHour(@fkj String r1, @fkj Continuation<? super Response<Boolean>> r2) {
        return kkw.h(this, r1, r2);
    }
}