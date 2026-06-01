package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.fkj;
import defpackage.jhm;
import defpackage.tnw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import titan.commons.CommonKt;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.ResponsePackage;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3AntiLostParameterCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3AntiLostParameterCommand.kt\ntitan/core/products/reflex_3/R3AntiLostParameterCommand\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,143:1\n14048#2,2:144\n*S KotlinDebug\n*F\n+ 1 R3AntiLostParameterCommand.kt\ntitan/core/products/reflex_3/R3AntiLostParameterCommand\n*L\n80#1:144,2\n*E\n"})
public final class R3AntiLostParameterCommand {

    @fkj
    public static final R3AntiLostParameterCommand INSTANCE = null;

    public enum DaysList extends Enum<DaysList> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ DaysList[] $VALUES = null;
        public static final DaysList FRIDAY = null;
        public static final DaysList MONDAY = null;
        public static final DaysList SATURDAY = null;
        public static final DaysList SUNDAY = null;
        public static final DaysList THURSDAY = null;
        public static final DaysList TUESDAY = null;
        public static final DaysList WEDNESDAY = null;

        private static final /* synthetic */ DaysList[] $values() {
            return new DaysList[]{MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY};
        }

        static {
            MONDAY = new DaysList("MONDAY", 0);
            TUESDAY = new DaysList("TUESDAY", 1);
            WEDNESDAY = new DaysList("WEDNESDAY", 2);
            THURSDAY = new DaysList("THURSDAY", 3);
            FRIDAY = new DaysList("FRIDAY", 4);
            SATURDAY = new DaysList("SATURDAY", 5);
            SUNDAY = new DaysList("SUNDAY", 6);
            DaysList[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
        }

        DaysList(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<DaysList> getEntries() {
            return $ENTRIES;
        }

        public static DaysList valueOf(String r1) {
            return (DaysList) Enum.valueOf(DaysList.class, r1);
        }

        public static DaysList[] values() {
            return (DaysList[]) $VALUES.clone();
        }
    }

    public enum Mode extends Enum<Mode> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ Mode[] $VALUES = null;

        @fkj
        public static final Companion Companion = null;
        public static final Mode LONG_DISTANCE_ANTI_LOST = null;
        public static final Mode MIDDLE_RANGE_DISTANCE_ANTI_LOST = null;
        public static final Mode NO_ANTI_LOST = null;
        public static final Mode SHORT_DISTANCE_ANTI_LOST = null;

        public static final class Companion {

            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

                static {
                    int[] r0 = new int[Mode.values().length];
                    r0[Mode.NO_ANTI_LOST.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
                L13:
                    r0[Mode.SHORT_DISTANCE_ANTI_LOST.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
                L19:
                    r0[Mode.MIDDLE_RANGE_DISTANCE_ANTI_LOST.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
                L15:
                    r0[Mode.LONG_DISTANCE_ANTI_LOST.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
                L7:
                    $EnumSwitchMapping$0 = r0;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            public final byte getValue(@fkj Mode r2) {
                r2.getClass();
                int r1 = WhenMappings.$EnumSwitchMapping$0[r2.ordinal()];
                if (r1 != 1) goto L5;
                return 0;
            L5:
                if (r1 != 2) goto L7;
                return 1;
            L7:
                if (r1 != 3) goto L9;
                return 2;
            L9:
                if (r1 != 4) goto L11;
                return 3;
            L11:
                tnw.a();
                return 0;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{NO_ANTI_LOST, SHORT_DISTANCE_ANTI_LOST, MIDDLE_RANGE_DISTANCE_ANTI_LOST, LONG_DISTANCE_ANTI_LOST};
        }

        static {
            NO_ANTI_LOST = new Mode("NO_ANTI_LOST", 0);
            SHORT_DISTANCE_ANTI_LOST = new Mode("SHORT_DISTANCE_ANTI_LOST", 1);
            MIDDLE_RANGE_DISTANCE_ANTI_LOST = new Mode("MIDDLE_RANGE_DISTANCE_ANTI_LOST", 2);
            LONG_DISTANCE_ANTI_LOST = new Mode("LONG_DISTANCE_ANTI_LOST", 3);
            Mode[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
            Companion = new Companion(null);
        }

        Mode(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String r1) {
            return (Mode) Enum.valueOf(Mode.class, r1);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    static {
        INSTANCE = new R3AntiLostParameterCommand();
    }

    private R3AntiLostParameterCommand() {
    }

    public static TaskPackage a(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    private final byte antilostDisconnect(boolean r1) {
        if (r1 == false) goto L4;
        String r0 = "1";
    L6:
        return (byte) CommonKt.toDecimal(r0);
    L4:
        r0 = "0";
        goto L6
    }

    private final byte repititionDays(boolean r6, ArrayList<DaysList> r7) {
        if (r6 == false) goto L5;
        String r62 = "1";
    L6:
        DaysList[] r1 = DaysList.values();
        int r2 = r1.length;
        int r3 = 0;
    L7:
        if (r3 >= r2) goto L14;
        if (r7.contains(r1[r3]) == false) goto L11;
        r62 = r62 + "1";
    L12:
        r3 = r3 + 1;
        goto L7
    L11:
        r62 = r62 + "0";
        goto L12
    L14:
        return (byte) CommonKt.toDecimal(StringsKt.reversed(r62).toString());
    L5:
        r62 = "0";
        goto L6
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
        R3AntiLostParameterCommandKt.access$getParseData$p().put(0, r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 64) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r3 = false;
        goto L6
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3AntiLostParameterCommandKt.R3_ANTI_LOST_PARAMETER_SETTING, new HashMap(R3AntiLostParameterCommandKt.access$getParseData$p()));
        R3AntiLostParameterCommandKt.access$getParseData$p().clear();
        return r3;
    }

    public final void setData(@fkj String r7) {
        r7.getClass();
        Mode r0 = Mode.SHORT_DISTANCE_ANTI_LOST;
        ArrayList<DaysList> r1 = new ArrayList();
        final byte[] r12 = {3, 64, Mode.Companion.getValue(r0), 56, 30, antilostDisconnect(false), 30, repititionDays(false, r1)};
        CommManagerKt.getSmartWearableManager(r7).getWearable().executeCommand(new jhm(r12));
    }
}