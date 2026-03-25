package ry0;

import G2.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: rr.F, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: TdBottomSheetItemUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u001b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJB\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0011\u0010&\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010'\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\"\u0010\u0012R\u0011\u0010(\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0012¨\u0006)"}, d2 = {"Lrr/F;", "", "", "contentContainerHeight", "progressContainerHeight", "emptyContainerHeight", "LG2/b;", "windowInsets", "", "isBottomContainerVisible", "<init>", "(IIILG2/b;Z)V", "a", "(IIILG2/b;Z)Lrr/F;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "h", "(I)I", "I", "getContentContainerHeight", "b", "getProgressContainerHeight", "c", "getEmptyContainerHeight", "d", "LG2/b;", "f", "()LG2/b;", "e", "Z", "g", "()Z", "contentContainerHeightWithInsets", "progressContainerHeightWithInsets", "emptyContainerHeightWithInsets", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class TdBottomSheetItemUiState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int contentContainerHeight;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int progressContainerHeight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int emptyContainerHeight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final b windowInsets;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isBottomContainerVisible;

    public TdBottomSheetItemUiState() {
        this(0, 0, 0, null, false, 31, null);
    }

    public static /* synthetic */ TdBottomSheetItemUiState b(TdBottomSheetItemUiState tdBottomSheetItemUiState, int i, int i2, int i3, b bVar, boolean z, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = tdBottomSheetItemUiState.contentContainerHeight;
        }
        if ((i4 & 2) != 0) {
            i2 = tdBottomSheetItemUiState.progressContainerHeight;
        }
        if ((i4 & 4) != 0) {
            i3 = tdBottomSheetItemUiState.emptyContainerHeight;
        }
        if ((i4 & 8) != 0) {
            bVar = tdBottomSheetItemUiState.windowInsets;
        }
        if ((i4 & 16) != 0) {
            z = tdBottomSheetItemUiState.isBottomContainerVisible;
        }
        boolean z2 = z;
        int i5 = i3;
        return tdBottomSheetItemUiState.a(i, i2, i5, bVar, z2);
    }

    public final TdBottomSheetItemUiState a(int contentContainerHeight, int progressContainerHeight, int emptyContainerHeight, b windowInsets, boolean isBottomContainerVisible) {
        Intrinsics.j(windowInsets, "windowInsets");
        return new TdBottomSheetItemUiState(contentContainerHeight, progressContainerHeight, emptyContainerHeight, windowInsets, isBottomContainerVisible);
    }

    public final int c() {
        return h(this.contentContainerHeight);
    }

    public final int d() {
        return h(this.emptyContainerHeight);
    }

    public final int e() {
        return h(this.progressContainerHeight);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TdBottomSheetItemUiState)) {
            return false;
        }
        TdBottomSheetItemUiState tdBottomSheetItemUiState = (TdBottomSheetItemUiState) other;
        return this.contentContainerHeight == tdBottomSheetItemUiState.contentContainerHeight && this.progressContainerHeight == tdBottomSheetItemUiState.progressContainerHeight && this.emptyContainerHeight == tdBottomSheetItemUiState.emptyContainerHeight && Intrinsics.e(this.windowInsets, tdBottomSheetItemUiState.windowInsets) && this.isBottomContainerVisible == tdBottomSheetItemUiState.isBottomContainerVisible;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final b getWindowInsets() {
        return this.windowInsets;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsBottomContainerVisible() {
        return this.isBottomContainerVisible;
    }

    public final int h(int i) {
        return i > 0 ? i + this.windowInsets.d : i;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.contentContainerHeight) * 31) + Integer.hashCode(this.progressContainerHeight)) * 31) + Integer.hashCode(this.emptyContainerHeight)) * 31) + this.windowInsets.hashCode()) * 31) + Boolean.hashCode(this.isBottomContainerVisible);
    }

    public String toString() {
        return "TdBottomSheetItemUiState(contentContainerHeight=" + this.contentContainerHeight + ", progressContainerHeight=" + this.progressContainerHeight + ", emptyContainerHeight=" + this.emptyContainerHeight + ", windowInsets=" + this.windowInsets + ", isBottomContainerVisible=" + this.isBottomContainerVisible + ")";
    }

    public TdBottomSheetItemUiState(int i, int i2, int i3, b bVar, boolean z) {
        Intrinsics.j(bVar, "windowInsets");
        this.contentContainerHeight = i;
        this.progressContainerHeight = i2;
        this.emptyContainerHeight = i3;
        this.windowInsets = bVar;
        this.isBottomContainerVisible = z;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getPhiList()" because "resultVar" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    public /* synthetic */ TdBottomSheetItemUiState(int r2, int r3, int r4, G2.b r5, boolean r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L5
            r2 = -2
        L5:
            r8 = r7 & 2
            r0 = 0
            if (r8 == 0) goto Lb
            r3 = r0
        Lb:
            r8 = r7 & 4
            if (r8 == 0) goto L10
            r4 = r0
        L10:
            r8 = r7 & 8
            if (r8 == 0) goto L16
            G2.b r5 = G2.b.e
        L16:
            r7 = r7 & 16
            if (r7 == 0) goto L21
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L27
        L21:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L27:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.TdBottomSheetItemUiState.<init>(int, int, int, G2.b, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
