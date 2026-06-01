package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.a35;
import defpackage.fkj;
import defpackage.mjm;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;
import titan.commons.CommonKt;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.ResponsePackage;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3ShortcutModeCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3ShortcutModeCommand.kt\ntitan/core/products/reflex_3/R3ShortcutModeCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,153:1\n14048#2,2:154\n14048#2,2:156\n14048#2,2:158\n14048#2,2:160\n*S KotlinDebug\n*F\n+ 1 R3ShortcutModeCommand.kt\ntitan/core/products/reflex_3/R3ShortcutModeCommand\n*L\n59#1:154,2\n72#1:156,2\n85#1:158,2\n98#1:160,2\n*E\n"})
public final class R3ShortcutModeCommand {

    @fkj
    public static final R3ShortcutModeCommand INSTANCE = null;

    public enum SportShortcut0 extends Enum<SportShortcut0> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ SportShortcut0[] $VALUES = null;
        public static final SportShortcut0 BADMINTON = null;
        public static final SportShortcut0 CLIMBING = null;
        public static final SportShortcut0 CYCLING = null;
        public static final SportShortcut0 HIKING = null;
        public static final SportShortcut0 OTHER = null;
        public static final SportShortcut0 RUNNING = null;
        public static final SportShortcut0 SWIMMING = null;
        public static final SportShortcut0 WALKING = null;

        private static final /* synthetic */ SportShortcut0[] $values() {
            return new SportShortcut0[]{WALKING, RUNNING, CYCLING, HIKING, SWIMMING, CLIMBING, BADMINTON, OTHER};
        }

        static {
            WALKING = new SportShortcut0("WALKING", 0);
            RUNNING = new SportShortcut0(DebugCoroutineInfoImplKt.RUNNING, 1);
            CYCLING = new SportShortcut0("CYCLING", 2);
            HIKING = new SportShortcut0("HIKING", 3);
            SWIMMING = new SportShortcut0("SWIMMING", 4);
            CLIMBING = new SportShortcut0("CLIMBING", 5);
            BADMINTON = new SportShortcut0("BADMINTON", 6);
            OTHER = new SportShortcut0("OTHER", 7);
            SportShortcut0[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
        }

        SportShortcut0(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<SportShortcut0> getEntries() {
            return $ENTRIES;
        }

        public static SportShortcut0 valueOf(String r1) {
            return (SportShortcut0) Enum.valueOf(SportShortcut0.class, r1);
        }

        public static SportShortcut0[] values() {
            return (SportShortcut0[]) $VALUES.clone();
        }
    }

    public enum SportShortcut1 extends Enum<SportShortcut1> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ SportShortcut1[] $VALUES = null;
        public static final SportShortcut1 DUMBBELLS = null;
        public static final SportShortcut1 ELLIPTICAL_BALL = null;
        public static final SportShortcut1 FITNESS = null;
        public static final SportShortcut1 PUSH_UPS = null;
        public static final SportShortcut1 SIT_UPS = null;
        public static final SportShortcut1 SPINNING = null;
        public static final SportShortcut1 TREADMILL = null;
        public static final SportShortcut1 WEIGHTLIFTING = null;

        private static final /* synthetic */ SportShortcut1[] $values() {
            return new SportShortcut1[]{FITNESS, SPINNING, ELLIPTICAL_BALL, TREADMILL, SIT_UPS, PUSH_UPS, DUMBBELLS, WEIGHTLIFTING};
        }

        static {
            FITNESS = new SportShortcut1(a35.W2, 0);
            SPINNING = new SportShortcut1("SPINNING", 1);
            ELLIPTICAL_BALL = new SportShortcut1("ELLIPTICAL_BALL", 2);
            TREADMILL = new SportShortcut1("TREADMILL", 3);
            SIT_UPS = new SportShortcut1("SIT_UPS", 4);
            PUSH_UPS = new SportShortcut1("PUSH_UPS", 5);
            DUMBBELLS = new SportShortcut1("DUMBBELLS", 6);
            WEIGHTLIFTING = new SportShortcut1("WEIGHTLIFTING", 7);
            SportShortcut1[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
        }

        SportShortcut1(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<SportShortcut1> getEntries() {
            return $ENTRIES;
        }

        public static SportShortcut1 valueOf(String r1) {
            return (SportShortcut1) Enum.valueOf(SportShortcut1.class, r1);
        }

        public static SportShortcut1[] values() {
            return (SportShortcut1[]) $VALUES.clone();
        }
    }

    public enum SportShortcut2 extends Enum<SportShortcut2> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ SportShortcut2[] $VALUES = null;
        public static final SportShortcut2 AEROBICS = null;
        public static final SportShortcut2 BASKETBALL = null;
        public static final SportShortcut2 FOOTBALL = null;
        public static final SportShortcut2 SKIPPING = null;
        public static final SportShortcut2 TABLE_TENNIS = null;
        public static final SportShortcut2 TENNIS = null;
        public static final SportShortcut2 VOLLEYBALL = null;
        public static final SportShortcut2 YOGA = null;

        private static final /* synthetic */ SportShortcut2[] $values() {
            return new SportShortcut2[]{AEROBICS, YOGA, SKIPPING, TABLE_TENNIS, BASKETBALL, FOOTBALL, VOLLEYBALL, TENNIS};
        }

        static {
            AEROBICS = new SportShortcut2("AEROBICS", 0);
            YOGA = new SportShortcut2("YOGA", 1);
            SKIPPING = new SportShortcut2("SKIPPING", 2);
            TABLE_TENNIS = new SportShortcut2("TABLE_TENNIS", 3);
            BASKETBALL = new SportShortcut2("BASKETBALL", 4);
            FOOTBALL = new SportShortcut2("FOOTBALL", 5);
            VOLLEYBALL = new SportShortcut2("VOLLEYBALL", 6);
            TENNIS = new SportShortcut2("TENNIS", 7);
            SportShortcut2[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
        }

        SportShortcut2(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<SportShortcut2> getEntries() {
            return $ENTRIES;
        }

        public static SportShortcut2 valueOf(String r1) {
            return (SportShortcut2) Enum.valueOf(SportShortcut2.class, r1);
        }

        public static SportShortcut2[] values() {
            return (SportShortcut2[]) $VALUES.clone();
        }
    }

    public enum SportShortcut3 extends Enum<SportShortcut3> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ SportShortcut3[] $VALUES = null;
        public static final SportShortcut3 BASEBALL = null;
        public static final SportShortcut3 DANCE = null;
        public static final SportShortcut3 GOLF = null;
        public static final SportShortcut3 SKATING = null;
        public static final SportShortcut3 SKIING = null;

        private static final /* synthetic */ SportShortcut3[] $values() {
            return new SportShortcut3[]{GOLF, BASEBALL, SKIING, SKATING, DANCE};
        }

        static {
            GOLF = new SportShortcut3("GOLF", 0);
            BASEBALL = new SportShortcut3("BASEBALL", 1);
            SKIING = new SportShortcut3("SKIING", 2);
            SKATING = new SportShortcut3("SKATING", 3);
            DANCE = new SportShortcut3("DANCE", 4);
            SportShortcut3[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
        }

        SportShortcut3(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<SportShortcut3> getEntries() {
            return $ENTRIES;
        }

        public static SportShortcut3 valueOf(String r1) {
            return (SportShortcut3) Enum.valueOf(SportShortcut3.class, r1);
        }

        public static SportShortcut3[] values() {
            return (SportShortcut3[]) $VALUES.clone();
        }
    }

    static {
        INSTANCE = new R3ShortcutModeCommand();
    }

    private R3ShortcutModeCommand() {
    }

    public static TaskPackage a(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    private final byte sportShortcut(ArrayList<SportShortcut0> r5) {
        SportShortcut0[] r4 = SportShortcut0.values();
        int r0 = r4.length;
        String r1 = "";
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        if (r5.contains(r4[r2]) == false) goto L7;
        r1 = r1 + "1";
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        r1 = r1 + "0";
        goto L8
    L10:
        return (byte) CommonKt.toDecimal(StringsKt.reversed(r1).toString());
    }

    private final byte sportShortcut1(ArrayList<SportShortcut1> r5) {
        SportShortcut1[] r4 = SportShortcut1.values();
        int r0 = r4.length;
        String r1 = "";
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        if (r5.contains(r4[r2]) == false) goto L7;
        r1 = r1 + "1";
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        r1 = r1 + "0";
        goto L8
    L10:
        return (byte) CommonKt.toDecimal(StringsKt.reversed(r1).toString());
    }

    private final byte sportShortcut2(ArrayList<SportShortcut2> r5) {
        SportShortcut2[] r4 = SportShortcut2.values();
        int r0 = r4.length;
        String r1 = "";
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        if (r5.contains(r4[r2]) == false) goto L7;
        r1 = r1 + "1";
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        r1 = r1 + "0";
        goto L8
    L10:
        return (byte) CommonKt.toDecimal(StringsKt.reversed(r1).toString());
    }

    private final byte sportShortcut3(ArrayList<SportShortcut3> r5) {
        SportShortcut3[] r4 = SportShortcut3.values();
        int r0 = r4.length;
        String r1 = "";
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        if (r5.contains(r4[r2]) == false) goto L7;
        r1 = r1 + "1";
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        r1 = r1 + "0";
        goto L8
    L10:
        return (byte) CommonKt.toDecimal(StringsKt.reversed(r1).toString());
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        if (r4.length != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == true) goto L12;
        if (r4[0] == 3) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length > 1) goto L14;
    L17:
        R3ShortcutModeCommandKt.access$getParseData$p().put(0, r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 46) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r3 = false;
        goto L6
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3ShortcutModeCommandKt.R3_SHORTCUT_MODE_SETTING, new HashMap(R3ShortcutModeCommandKt.access$getParseData$p()));
        R3ShortcutModeCommandKt.access$getParseData$p().clear();
        return r3;
    }

    public final void setData(@fkj String r8) {
        r8.getClass();
        ArrayList<SportShortcut0> r0 = new ArrayList();
        ArrayList<SportShortcut1> r1 = new ArrayList();
        ArrayList<SportShortcut2> r2 = new ArrayList();
        ArrayList<SportShortcut3> r3 = new ArrayList();
        final byte[] r32 = {3, 46, sportShortcut(r0), sportShortcut1(r1), sportShortcut2(r2), sportShortcut3(r3)};
        CommManagerKt.getSmartWearableManager(r8).getWearable().executeCommand(new mjm(r32));
    }
}