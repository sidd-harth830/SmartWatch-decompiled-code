package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.fim;
import defpackage.fkj;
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
public final class R3HandWearCommand {

    @fkj
    public static final R3HandWearCommand INSTANCE = null;

    public enum Status extends Enum<Status> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ Status[] $VALUES = null;

        @fkj
        public static final Companion Companion = null;
        public static final Status LEFT = null;
        public static final Status RIGHT = null;

        public static final class Companion {

            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

                static {
                    int[] r0 = new int[Status.values().length];
                    r0[Status.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
                L9:
                    r0[Status.RIGHT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
                L5:
                    $EnumSwitchMapping$0 = r0;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            public final byte getValue(@fkj Status r2) {
                r2.getClass();
                int r1 = WhenMappings.$EnumSwitchMapping$0[r2.ordinal()];
                if (r1 != 1) goto L5;
                return 0;
            L5:
                if (r1 != 2) goto L7;
                return 1;
            L7:
                tnw.a();
                return 0;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ Status[] $values() {
            return new Status[]{LEFT, RIGHT};
        }

        static {
            LEFT = new Status("LEFT", 0);
            RIGHT = new Status("RIGHT", 1);
            Status[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
            Companion = new Companion(null);
        }

        Status(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }
    }

    static {
        INSTANCE = new R3HandWearCommand();
    }

    private R3HandWearCommand() {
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
        R3HandWearCommandKt.access$getParseData$p().put(0, r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 34) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r3 = false;
        goto L6
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3HandWearCommandKt.R3_HAND_WEAR_SETTING, new HashMap(R3HandWearCommandKt.access$getParseData$p()));
        R3HandWearCommandKt.access$getParseData$p().clear();
        return r3;
    }

    public final void setData(@fkj String r4) {
        r4.getClass();
        final byte[] r1 = {3, 34, Status.Companion.getValue(Status.RIGHT)};
        CommManagerKt.getSmartWearableManager(r4).getWearable().executeCommand(new fim(r1));
    }
}