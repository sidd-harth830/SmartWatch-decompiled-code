package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.fkj;
import defpackage.khm;
import defpackage.tnw;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.ResponsePackage;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3AntilostReminderCommand {

    @fkj
    public static final R3AntilostReminderCommand INSTANCE = null;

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
        INSTANCE = new R3AntilostReminderCommand();
    }

    private R3AntilostReminderCommand() {
    }

    public static TaskPackage a(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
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
        R3AntilostReminderCommandKt.access$getParseData$p().put(0, r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 33) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r3 = false;
        goto L6
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3AntilostReminderCommandKt.R3_ANTILOST_REMINDER_SETTING, new HashMap(R3AntilostReminderCommandKt.access$getParseData$p()));
        R3AntilostReminderCommandKt.access$getParseData$p().clear();
        return r3;
    }

    public final void setData(@fkj String r4) {
        r4.getClass();
        final byte[] r1 = {3, 33, Mode.Companion.getValue(Mode.MIDDLE_RANGE_DISTANCE_ANTI_LOST)};
        CommManagerKt.getSmartWearableManager(r4).getWearable().executeCommand(new khm(r1));
    }
}