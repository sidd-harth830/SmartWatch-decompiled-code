package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.wkm;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.CoreWeatherForecast;
import titan.commons.WeatherConditions;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3WeatherForecastCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3WeatherForecastCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3WeatherForecastCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3WeatherForecastCommand callback(@fkj DataCallback<Boolean> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        if (r4.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L12;
        if (r4[0] == 10) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length > 1) goto L14;
    L17:
        parse(r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 1) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<Boolean> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse(@fkj byte[] r4) {
        r4.getClass();
        if (r4.length >= 3) goto L6;
        failed();
        return;
    L6:
        DataCallback<Boolean> r3 = this.listener;
        if (r3 == null) goto L14;
        int r1 = 2;
        if (CommonKt.asInt(r4[2]) != 0) goto L11;
        boolean r42 = true;
    L12:
        r3.onResult(new Response.Status(r42, null, r1, 0 == true ? 1 : 0));
        return;
    L11:
        r42 = false;
        goto L12
    }

    @fkj
    public final R3WeatherForecastCommand setData(@fkj CoreWeatherForecast.R3WeatherForecast r20) {
        r20.getClass();
        WeatherConditions.Companion r1 = WeatherConditions.Companion;
        final byte[] r12 = {10, 1, r1.getValue(r20.getCurrentWeatherCond()), (byte) r20.getCurrentTemp(), (byte) r20.getCurrentMaxTemp(), (byte) r20.getCurrentMinTemp(), (byte) r20.getHumidity(), (byte) r20.getUvIntensity(), (byte) r20.getPollutionIndex(), r1.getValue(r20.getWeatherCond1()), (byte) r20.getMaxTemp1(), (byte) r20.getMinTemp1(), r1.getValue(r20.getWeatherCond2()), (byte) r20.getMaxTemp2(), (byte) r20.getMinTemp2(), r1.getValue(r20.getWeatherCond3()), (byte) r20.getMaxTemp3(), (byte) r20.getMinTemp3()};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new wkm(r12, this));
        return this;
    }
}