package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.fkj;
import defpackage.tnw;
import defpackage.vjm;
import fastrack.reflex.data.api.RetrofitBuilderV2Kt;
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
public final class R3SmartphoneSettingsCommand {

    @fkj
    public static final R3SmartphoneSettingsCommand INSTANCE = null;

    public enum Systemtype extends Enum<Systemtype> {
        private static final /* synthetic */ EnumEntries $ENTRIES = null;
        private static final /* synthetic */ Systemtype[] $VALUES = null;
        public static final Systemtype ANDROID = null;

        @fkj
        public static final Companion Companion = null;
        public static final Systemtype IOS = null;

        public static final class Companion {

            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

                static {
                    int[] r0 = new int[Systemtype.values().length];
                    r0[Systemtype.IOS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
                L9:
                    r0[Systemtype.ANDROID.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
                L5:
                    $EnumSwitchMapping$0 = r0;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }

            public final byte getValue(@fkj Systemtype r1) {
                r1.getClass();
                int r0 = WhenMappings.$EnumSwitchMapping$0[r1.ordinal()];
                if (r0 != 1) goto L5;
                return 1;
            L5:
                if (r0 != 2) goto L7;
                return 2;
            L7:
                tnw.a();
                return 0;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ Systemtype[] $values() {
            return new Systemtype[]{IOS, ANDROID};
        }

        static {
            IOS = new Systemtype("IOS", 0);
            ANDROID = new Systemtype(RetrofitBuilderV2Kt.ANDROID, 1);
            Systemtype[] r0 = $values();
            $VALUES = r0;
            $ENTRIES = EnumEntriesKt.enumEntries(r0);
            Companion = new Companion(null);
        }

        Systemtype(String r1, int r2) {
        }

        @fkj
        public static EnumEntries<Systemtype> getEntries() {
            return $ENTRIES;
        }

        public static Systemtype valueOf(String r1) {
            return (Systemtype) Enum.valueOf(Systemtype.class, r1);
        }

        public static Systemtype[] values() {
            return (Systemtype[]) $VALUES.clone();
        }
    }

    static {
        INSTANCE = new R3SmartphoneSettingsCommand();
    }

    private R3SmartphoneSettingsCommand() {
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
        R3SmartphoneSettingsCommandKt.access$getParseData$p().put(0, r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 35) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r3 = false;
        goto L6
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3SmartphoneSettingsCommandKt.R3_SMARTPHONE_SETTING, new HashMap(R3SmartphoneSettingsCommandKt.access$getParseData$p()));
        R3SmartphoneSettingsCommandKt.access$getParseData$p().clear();
        return r3;
    }

    public final void setData(@fkj String r5) {
        r5.getClass();
        final byte[] r0 = {3, 35, Systemtype.Companion.getValue(Systemtype.ANDROID), 9};
        CommManagerKt.getSmartWearableManager(r5).getWearable().executeCommand(new vjm(r0));
    }
}