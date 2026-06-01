package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.fkj;
import defpackage.q3y;
import defpackage.tnw;
import defpackage.vhm;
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
public final class R3DisplaymodeSettingsCommand {

    @fkj
    public static final R3DisplaymodeSettingsCommand INSTANCE = null;

    public enum DisplayMode extends Enum<DisplayMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ DisplayMode[] $VALUES = null;

        @fkj
        public static final Companion Companion = null;
        public static final DisplayMode DEFAULT = null;
        public static final DisplayMode FLIP_180_DEGREES = null;
        public static final DisplayMode HORIZONTAL_SCREEN = null;
        public static final DisplayMode VERTICAL_SCREEN = null;

        public static final class Companion {

            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

                static {
                    int[] r0 = new int[DisplayMode.values().length];
                    r0[DisplayMode.DEFAULT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
                L13:
                    r0[DisplayMode.HORIZONTAL_SCREEN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
                L19:
                    r0[DisplayMode.VERTICAL_SCREEN.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
                L15:
                    r0[DisplayMode.FLIP_180_DEGREES.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
                L7:
                    $EnumSwitchMapping$0 = r0;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            public final byte getValue(@fkj DisplayMode r2) {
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

        private static final /* synthetic */ DisplayMode[] $values() {
            return new DisplayMode[]{DEFAULT, HORIZONTAL_SCREEN, VERTICAL_SCREEN, FLIP_180_DEGREES};
        }

        static {
            DEFAULT = new DisplayMode(q3y.a.o0, 0);
            HORIZONTAL_SCREEN = new DisplayMode("HORIZONTAL_SCREEN", 1);
            VERTICAL_SCREEN = new DisplayMode("VERTICAL_SCREEN", 2);
            FLIP_180_DEGREES = new DisplayMode("FLIP_180_DEGREES", 3);
            DisplayMode[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
            Companion = new Companion(null);
        }

        DisplayMode(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<DisplayMode> getEntries() {
            return $ENTRIES;
        }

        public static DisplayMode valueOf(String r1) {
            return (DisplayMode) Enum.valueOf(DisplayMode.class, r1);
        }

        public static DisplayMode[] values() {
            return (DisplayMode[]) $VALUES.clone();
        }
    }

    static {
        INSTANCE = new R3DisplaymodeSettingsCommand();
    }

    private R3DisplaymodeSettingsCommand() {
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
        R3DisplaymodeSettingsCommandKt.access$getParseData$p().put(0, r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 43) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r3 = false;
        goto L6
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3DisplaymodeSettingsCommandKt.R3_DISPLAYMODE_SETTING, new HashMap(R3DisplaymodeSettingsCommandKt.access$getParseData$p()));
        R3DisplaymodeSettingsCommandKt.access$getParseData$p().clear();
        return r3;
    }

    public final void setData(@fkj String r4) {
        r4.getClass();
        final byte[] r1 = {3, 43, DisplayMode.Companion.getValue(DisplayMode.VERTICAL_SCREEN)};
        CommManagerKt.getSmartWearableManager(r4).getWearable().executeCommand(new vhm(r1));
    }
}