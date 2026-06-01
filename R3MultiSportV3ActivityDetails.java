package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class R3MultiSportV3ActivityDetails {

    @fkj
    private final TreeMap<Integer, Integer> calorieDetails;

    @fkj
    private final TreeMap<Integer, Integer> distanceDetails;

    @fkj
    private final TreeMap<Integer, Integer> stepsDetails;

    public /* synthetic */ R3MultiSportV3ActivityDetails(TreeMap r1, TreeMap r2, TreeMap r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = new TreeMap();
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = new TreeMap();
    L9:
        if ((r4 & 4) == 0) goto L11;
        r3 = new TreeMap();
    L11:
        this(r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ R3MultiSportV3ActivityDetails copy$default(R3MultiSportV3ActivityDetails r0, TreeMap r1, TreeMap r2, TreeMap r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.stepsDetails;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.calorieDetails;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.distanceDetails;
    L12:
        return r0.copy(r1, r2, r3);
    }

    @fkj
    public final TreeMap<Integer, Integer> component1() {
        return this.stepsDetails;
    }

    @fkj
    public final TreeMap<Integer, Integer> component2() {
        return this.calorieDetails;
    }

    @fkj
    public final TreeMap<Integer, Integer> component3() {
        return this.distanceDetails;
    }

    @fkj
    public final R3MultiSportV3ActivityDetails copy(@fkj TreeMap<Integer, Integer> r1, @fkj TreeMap<Integer, Integer> r2, @fkj TreeMap<Integer, Integer> r3) {
        r1.getClass();
        r2.getClass();
        r3.getClass();
        return new R3MultiSportV3ActivityDetails(r1, r2, r3);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof R3MultiSportV3ActivityDetails) == true) goto L8;
        return false;
    L8:
        R3MultiSportV3ActivityDetails r52 = (R3MultiSportV3ActivityDetails) r5;
        if (Intrinsics.areEqual(this.stepsDetails, r52.stepsDetails) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.areEqual(this.calorieDetails, r52.calorieDetails) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.areEqual(this.distanceDetails, r52.distanceDetails) == true) goto L17;
        return false;
    L17:
        return true;
    }

    @fkj
    public final TreeMap<Integer, Integer> getCalorieDetails() {
        return this.calorieDetails;
    }

    @fkj
    public final TreeMap<Integer, Integer> getDistanceDetails() {
        return this.distanceDetails;
    }

    @fkj
    public final TreeMap<Integer, Integer> getStepsDetails() {
        return this.stepsDetails;
    }

    public int hashCode() {
        return (((this.stepsDetails.hashCode() * 31) + this.calorieDetails.hashCode()) * 31) + this.distanceDetails.hashCode();
    }

    @fkj
    public String toString() {
        return "R3MultiSportV3ActivityDetails(stepsDetails=" + this.stepsDetails + ", calorieDetails=" + this.calorieDetails + ", distanceDetails=" + this.distanceDetails + ")";
    }

    public R3MultiSportV3ActivityDetails(@fkj TreeMap<Integer, Integer> r1, @fkj TreeMap<Integer, Integer> r2, @fkj TreeMap<Integer, Integer> r3) {
        r1.getClass();
        r2.getClass();
        r3.getClass();
        this.stepsDetails = r1;
        this.calorieDetails = r2;
        this.distanceDetails = r3;
    }

    public R3MultiSportV3ActivityDetails() {
        TreeMap r1 = null;
        TreeMap r2 = null;
        TreeMap r3 = null;
        this(r1, r2, r3, 7, null);
    }
}