package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.fkm;
import defpackage.gpj;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Pair;
import kotlin.text.StringsKt;
import titan.commons.AlarmType;
import titan.commons.CommonKt;
import titan.commons.LangSupport;
import titan.commons.NotificationType;
import titan.commons.SupportedFeatures;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3SupportedFeaturesCommand implements DataCommand {

    @gpj
    private DataCallback<SupportedFeatures> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3SupportedFeaturesCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3SupportedFeaturesCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{2, 2}, r11.getKey(), r6, r7, 96, null);
    }

    private final ArrayList<AlarmType> getAlarmType(byte r4) {
        String r3 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r4, false, 1, null), 8, '0')).toString();
        ArrayList<AlarmType> r42 = new ArrayList();
        if (r3.charAt(0) != '1') goto L6;
        r42.add(AlarmType.GET_UP);
    L6:
        if (r3.charAt(1) != '1') goto L9;
        r42.add(AlarmType.SLEEP);
    L9:
        if (r3.charAt(2) != '1') goto L12;
        r42.add(AlarmType.TRAINING);
    L12:
        if (r3.charAt(3) != '1') goto L15;
        r42.add(AlarmType.TAKE_MEDICINE);
    L15:
        if (r3.charAt(4) != '1') goto L18;
        r42.add(AlarmType.DATE);
    L18:
        if (r3.charAt(5) != '1') goto L21;
        r42.add(AlarmType.PARTY);
    L21:
        if (r3.charAt(6) != '1') goto L24;
        r42.add(AlarmType.MEETING);
    L24:
        if (r3.charAt(7) != '1') goto L26;
        r42.add(AlarmType.OTHER);
    L26:
        return r42;
    }

    private final CallNotify getCallNotification(byte r7) {
        boolean r0 = false;
        String r6 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r7, false, 1, null), 8, '0')).toString();
        if (r6.charAt(0) != '1') goto L5;
        boolean r2 = true;
    L7:
        if (r6.charAt(1) != '1') goto L9;
        boolean r4 = true;
    L11:
        if (r6.charAt(2) != '1') goto L14;
        r0 = true;
    L14:
        return new CallNotify(r2, r4, r0);
    L9:
        r4 = false;
        goto L11
    L5:
        r2 = false;
        goto L7
    }

    private final ControlFunction getControlFunction(byte r11) {
        String r10 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r11, false, 1, null), 8, '0')).toString();
        if (r10.charAt(0) != '1') goto L5;
        char r112 = '1';
        boolean r3 = true;
    L7:
        if (r10.charAt(1) != r112) goto L9;
        boolean r4 = true;
    L11:
        if (r10.charAt(2) != r112) goto L13;
        boolean r5 = true;
    L15:
        if (r10.charAt(3) != r112) goto L17;
        boolean r6 = true;
    L19:
        if (r10.charAt(4) != r112) goto L21;
        boolean r7 = true;
    L23:
        if (r10.charAt(5) != r112) goto L25;
        boolean r8 = true;
    L27:
        if (r10.charAt(6) != r112) goto L29;
        boolean r9 = true;
    L31:
        return new ControlFunction(r3, r4, r5, r6, r7, r8, r9);
    L29:
        r9 = false;
        goto L31
    L25:
        r8 = false;
        goto L27
    L21:
        r7 = false;
        goto L23
    L17:
        r6 = false;
        goto L19
    L13:
        r5 = false;
        goto L15
    L9:
        r4 = false;
        goto L11
    L5:
        r112 = '1';
        r3 = false;
        goto L7
    }

    private final ArrayList<LangSupport> getLanguageSupport(byte r4) {
        String r3 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r4, false, 1, null), 8, '0')).toString();
        ArrayList<LangSupport> r42 = new ArrayList();
        if (r3.charAt(0) != '1') goto L6;
        r42.add(LangSupport.CHINESE);
    L6:
        if (r3.charAt(1) != '1') goto L9;
        r42.add(LangSupport.ENGLISH);
    L9:
        if (r3.charAt(2) != '1') goto L12;
        r42.add(LangSupport.FRENCH);
    L12:
        if (r3.charAt(3) != '1') goto L15;
        r42.add(LangSupport.GERMAN);
    L15:
        if (r3.charAt(4) != '1') goto L18;
        r42.add(LangSupport.ITALIAN);
    L18:
        if (r3.charAt(5) != '1') goto L21;
        r42.add(LangSupport.SPANISH);
    L21:
        if (r3.charAt(6) != '1') goto L24;
        r42.add(LangSupport.JAPANESE);
    L24:
        if (r3.charAt(7) != '1') goto L26;
        r42.add(LangSupport.CZECH);
    L26:
        return r42;
    }

    private final MainFunction getMainFunction(byte r22, byte r23) {
        String r3 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r22, false, 1, null), 8, '0')).toString();
        String r2 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r23, false, 1, null), 8, '0')).toString();
        if (r3.charAt(0) != '1') goto L5;
        boolean r5 = true;
    L7:
        if (r3.charAt(1) != '1') goto L9;
        boolean r7 = true;
    L11:
        if (r3.charAt(2) != '1') goto L13;
        boolean r9 = r7;
        boolean r72 = true;
    L15:
        if (r3.charAt(3) != '1') goto L17;
        boolean r11 = true;
    L19:
        if (r3.charAt(4) != '1') goto L21;
        boolean r13 = r9;
        boolean r92 = true;
    L23:
        if (r3.charAt(5) != '1') goto L25;
        boolean r15 = true;
    L27:
        if (r3.charAt(6) != '1') goto L29;
        boolean r12 = r11;
        boolean r112 = true;
    L31:
        if (r3.charAt(7) != '1') goto L33;
        boolean r32 = r12;
        boolean r122 = true;
    L35:
        if (r2.charAt(0) != '1') goto L37;
        boolean r14 = r13;
        boolean r132 = true;
    L39:
        if (r2.charAt(1) != '1') goto L41;
        boolean r0 = r14;
        boolean r142 = true;
    L43:
        if (r2.charAt(2) != '1') goto L45;
        boolean r8 = r15;
        boolean r152 = true;
    L47:
        if (r2.charAt(3) != '1') goto L50;
        boolean r10 = true;
    L52:
        if (r2.charAt(4) != '1') goto L55;
        boolean r1 = true;
    L54:
        boolean r21 = r0;
        if (r2.charAt(5) != '1') goto L60;
        boolean r222 = true;
    L62:
        if (r2.charAt(6) != '1') goto L65;
        boolean r19 = true;
    L67:
        if (r2.charAt(7) != '1') goto L70;
        boolean r20 = true;
    L69:
        boolean r16 = r10;
        return new MainFunction(r5, r21, r72, r32, r92, r8, r112, r122, r132, r142, r152, r16, r1, r222, r19, r20);
    L70:
        r20 = false;
        goto L69
    L65:
        r19 = false;
        goto L67
    L60:
        r222 = false;
        goto L62
    L55:
        r1 = false;
        goto L54
    L50:
        r10 = false;
        goto L52
    L45:
        r8 = r15;
        r152 = false;
        goto L47
    L41:
        r0 = r14;
        r142 = false;
        goto L43
    L37:
        r14 = r13;
        r132 = false;
        goto L39
    L33:
        r32 = r12;
        r122 = false;
        goto L35
    L29:
        r12 = r11;
        r112 = false;
        goto L31
    L25:
        r15 = false;
        goto L27
    L21:
        r13 = r9;
        r92 = false;
        goto L23
    L17:
        r11 = false;
        goto L19
    L13:
        r9 = r7;
        r72 = false;
        goto L15
    L9:
        r7 = false;
        goto L11
    L5:
        r5 = false;
        goto L7
    }

    private final ArrayList<NotificationType> getMessageNotifications(byte r9, byte r10, byte r11, byte r12) {
        String r92 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r9, false, 1, null), 8, '0')).toString();
        String r102 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r10, false, 1, null), 8, '0')).toString();
        String r112 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r11, false, 1, null), 8, '0')).toString();
        String r122 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r12, false, 1, null), 8, '0')).toString();
        ArrayList<NotificationType> r1 = new ArrayList();
        if (r92.charAt(0) != '1') goto L6;
        r1.add(NotificationType.MSG_CONTACT_REMIND);
    L6:
        if (r92.charAt(1) != '1') goto L9;
        r1.add(NotificationType.MSG_NUMBER_REMIND);
    L9:
        if (r92.charAt(2) != '1') goto L12;
        r1.add(NotificationType.MSG_REMIND);
    L12:
        if (r102.charAt(0) != '1') goto L15;
        r1.add(NotificationType.SMS);
    L15:
        if (r102.charAt(1) != '1') goto L18;
        r1.add(NotificationType.EMAIL);
    L18:
        if (r102.charAt(2) != '1') goto L21;
        r1.add(NotificationType.QQ);
    L21:
        if (r102.charAt(3) != '1') goto L24;
        r1.add(NotificationType.WE_CHAT);
    L24:
        if (r102.charAt(4) != '1') goto L27;
        r1.add(NotificationType.WEIBO);
    L27:
        if (r102.charAt(5) != '1') goto L30;
        r1.add(NotificationType.FACE_BOOK);
    L30:
        if (r102.charAt(6) != '1') goto L33;
        r1.add(NotificationType.TWITTER);
    L33:
        if (r102.charAt(7) != '1') goto L36;
        r1.add(NotificationType.OTHERS);
    L36:
        if (r112.charAt(0) != '1') goto L39;
        r1.add(NotificationType.WHATS_APP);
    L39:
        if (r112.charAt(1) != '1') goto L42;
        r1.add(NotificationType.MESSENGER);
    L42:
        if (r112.charAt(2) != '1') goto L45;
        r1.add(NotificationType.INSTAGRAM);
    L45:
        if (r112.charAt(3) != '1') goto L48;
        r1.add(NotificationType.LINKED_IN);
    L48:
        if (r112.charAt(4) != '1') goto L51;
        r1.add(NotificationType.CALENDAR_EVENT);
    L51:
        if (r112.charAt(5) != '1') goto L54;
        r1.add(NotificationType.SKYPE);
    L54:
        if (r112.charAt(6) != '1') goto L57;
        r1.add(NotificationType.ALARM_EVENT);
    L57:
        if (r112.charAt(7) != '1') goto L60;
        r1.add(NotificationType.POKE_MAN);
    L60:
        if (r122.charAt(0) != '1') goto L63;
        r1.add(NotificationType.VKONTAKTE);
    L63:
        if (r122.charAt(1) != '1') goto L66;
        r1.add(NotificationType.LINE);
    L66:
        if (r122.charAt(2) != '1') goto L69;
        r1.add(NotificationType.VIBER);
    L69:
        if (r122.charAt(3) != '1') goto L72;
        r1.add(NotificationType.KAKAO_TALK);
    L72:
        if (r122.charAt(4) != '1') goto L75;
        r1.add(NotificationType.GMAIL);
    L75:
        if (r122.charAt(5) != '1') goto L78;
        r1.add(NotificationType.OUT_LOOK);
    L78:
        if (r122.charAt(6) != '1') goto L81;
        r1.add(NotificationType.SNAP_CHAT);
    L81:
        if (r122.charAt(7) != '1') goto L83;
        r1.add(NotificationType.TELEGRAM);
    L83:
        return r1;
    }

    private final OtherFunction getOtherFunction(byte r22, byte r23) {
        String r3 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r22, false, 1, null), 8, '0')).toString();
        String r2 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r23, false, 1, null), 8, '0')).toString();
        if (r3.charAt(0) != '1') goto L5;
        boolean r5 = true;
    L7:
        if (r3.charAt(1) != '1') goto L9;
        boolean r7 = true;
    L11:
        if (r3.charAt(2) != '1') goto L13;
        boolean r9 = r7;
        boolean r72 = true;
    L15:
        if (r3.charAt(3) != '1') goto L17;
        boolean r11 = true;
    L19:
        if (r3.charAt(4) != '1') goto L21;
        boolean r13 = r9;
        boolean r92 = true;
    L23:
        if (r3.charAt(5) != '1') goto L25;
        boolean r15 = true;
    L27:
        if (r3.charAt(6) != '1') goto L29;
        boolean r12 = r11;
        boolean r112 = true;
    L31:
        if (r3.charAt(7) != '1') goto L33;
        boolean r32 = r12;
        boolean r122 = true;
    L35:
        if (r2.charAt(0) != '1') goto L37;
        boolean r14 = r13;
        boolean r132 = true;
    L39:
        if (r2.charAt(1) != '1') goto L41;
        boolean r0 = r14;
        boolean r142 = true;
    L43:
        if (r2.charAt(2) != '1') goto L45;
        boolean r8 = r15;
        boolean r152 = true;
    L47:
        if (r2.charAt(3) != '1') goto L50;
        boolean r10 = true;
    L52:
        if (r2.charAt(4) != '1') goto L55;
        boolean r1 = true;
    L54:
        boolean r21 = r0;
        if (r2.charAt(5) != '1') goto L60;
        boolean r222 = true;
    L62:
        if (r2.charAt(6) != '1') goto L65;
        boolean r19 = true;
    L67:
        if (r2.charAt(7) != '1') goto L70;
        boolean r20 = true;
    L69:
        boolean r16 = r10;
        return new OtherFunction(r5, r21, r72, r32, r92, r8, r112, r122, r132, r142, r152, r16, r1, r222, r19, r20);
    L70:
        r20 = false;
        goto L69
    L65:
        r19 = false;
        goto L67
    L60:
        r222 = false;
        goto L62
    L55:
        r1 = false;
        goto L54
    L50:
        r10 = false;
        goto L52
    L45:
        r8 = r15;
        r152 = false;
        goto L47
    L41:
        r0 = r14;
        r142 = false;
        goto L43
    L37:
        r14 = r13;
        r132 = false;
        goto L39
    L33:
        r32 = r12;
        r122 = false;
        goto L35
    L29:
        r12 = r11;
        r112 = false;
        goto L31
    L25:
        r15 = false;
        goto L27
    L21:
        r13 = r9;
        r92 = false;
        goto L23
    L17:
        r11 = false;
        goto L19
    L13:
        r9 = r7;
        r72 = false;
        goto L15
    L9:
        r7 = false;
        goto L11
    L5:
        r5 = false;
        goto L7
    }

    private final ArrayList<Integer> getSportType(byte r1, byte r2, byte r3, byte r4) {
        return new ArrayList();
    }

    @fkj
    public final R3SupportedFeaturesCommand callback(@fkj DataCallback<SupportedFeatures> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fkj
    public final ResponseStatus check(@fkj byte[] r5) {
        r5.getClass();
        boolean r1 = false;
        if (r5.length != 0) goto L5;
        byte r0 = true;
    L6:
        int r3 = 2;
        if (r0 == true) goto L13;
        if (r5[0] == 2) goto L13;
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (r5.length <= 1) goto L19;
        if (r5[1] == 2) goto L19;
        return ResponseStatus.INCOMPATIBLE;
    L19:
        if (r5.length >= 20) goto L25;
        DataCallback<SupportedFeatures> r4 = this.listener;
        if (r4 == null) goto L24;
        r4.onResult(new Response.Status(r1, null, r3, 0 == true ? 1 : 0));
    L24:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L25:
        parse(r5);
        return ResponseStatus.COMPLETED;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<SupportedFeatures> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3SupportedFeaturesCommand get() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new fkm(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse(@fkj byte[] r15) {
        r15.getClass();
        MainFunction r4 = getMainFunction(r15[2], r15[6]);
        int r5 = CommonKt.asInt(r15[3]);
        ArrayList<AlarmType> r6 = getAlarmType(r15[4]);
        ControlFunction r7 = getControlFunction(r15[5]);
        CallNotify r8 = getCallNotification(r15[6]);
        ArrayList<NotificationType> r10 = getMessageNotifications(r15[7], r15[9], r15[10], r15[17]);
        R3SupportedFeatures r3 = new R3SupportedFeatures(r4, r5, r6, r7, r8, getOtherFunction(r15[8], r15[11]), r10, getSportType(r15[12], r15[13], r15[14], r15[15]), r15[18], getLanguageSupport(r15[19]));
        String r152 = CommonKt.getGson().toJson(r3).toString();
        System.out.println(r152);
        DataCallback<SupportedFeatures> r14 = this.listener;
        if (r14 == null) goto L6;
        r14.onResult(new Response.Result(r3));
        return;
    }
}