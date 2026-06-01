package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.fkj;
import defpackage.tnw;
import defpackage.uhm;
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
public final class R3ClockfaceSettingsCommand {

    @fkj
    public static final R3ClockfaceSettingsCommand INSTANCE = null;

    public enum ClockfaceId extends Enum<ClockfaceId> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ ClockfaceId[] $VALUES = null;

        @fkj
        public static final Companion Companion = null;
        public static final ClockfaceId FACE1 = null;
        public static final ClockfaceId FACE2 = null;
        public static final ClockfaceId FACE3 = null;
        public static final ClockfaceId FACE4 = null;
        public static final ClockfaceId INVALID = null;

        public static final class Companion {

            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

                static {
                    int[] r0 = new int[ClockfaceId.values().length];
                    r0[ClockfaceId.INVALID.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
                L15:
                    r0[ClockfaceId.FACE1.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
                L23:
                    r0[ClockfaceId.FACE2.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
                L17:
                    r0[ClockfaceId.FACE3.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
                L19:
                    r0[ClockfaceId.FACE4.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
                L8:
                    $EnumSwitchMapping$0 = r0;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            public final byte getValue(@fkj ClockfaceId r2) {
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
                if (r1 != 5) goto L13;
                return 4;
            L13:
                tnw.a();
                return 0;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ ClockfaceId[] $values() {
            return new ClockfaceId[]{INVALID, FACE1, FACE2, FACE3, FACE4};
        }

        static {
            INVALID = new ClockfaceId("INVALID", 0);
            FACE1 = new ClockfaceId("FACE1", 1);
            FACE2 = new ClockfaceId("FACE2", 2);
            FACE3 = new ClockfaceId("FACE3", 3);
            FACE4 = new ClockfaceId("FACE4", 4);
            ClockfaceId[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
            Companion = new Companion(null);
        }

        ClockfaceId(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<ClockfaceId> getEntries() {
            return $ENTRIES;
        }

        public static ClockfaceId valueOf(String r1) {
            return (ClockfaceId) Enum.valueOf(ClockfaceId.class, r1);
        }

        public static ClockfaceId[] values() {
            return (ClockfaceId[]) $VALUES.clone();
        }
    }

    static {
        INSTANCE = new R3ClockfaceSettingsCommand();
    }

    private R3ClockfaceSettingsCommand() {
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
        R3ClockfaceSettingsCommandKt.access$getParseData$p().put(0, r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 18) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r3 = false;
        goto L6
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3ClockfaceSettingsCommandKt.R3_CLOCKFACE_SETTING, new HashMap(R3ClockfaceSettingsCommandKt.access$getParseData$p()));
        R3ClockfaceSettingsCommandKt.access$getParseData$p().clear();
        return r3;
    }

    public final void setData(@fkj String r4) {
        r4.getClass();
        final byte[] r1 = {3, 18, ClockfaceId.Companion.getValue(ClockfaceId.FACE1)};
        CommManagerKt.getSmartWearableManager(r4).getWearable().executeCommand(new uhm(r1));
    }
}