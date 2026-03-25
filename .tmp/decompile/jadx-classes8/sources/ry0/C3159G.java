package ry0;

import G2.b;
import androidx.lifecycle.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import uy0.C;
import uy0.Q;
import uy0.T;

/* JADX INFO: renamed from: rr.G, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TdBottomSheetItemViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lrr/G;", "Landroidx/lifecycle/i0;", "<init>", "()V", "LG2/b;", "insets", "", "e2", "(LG2/b;)V", "", "height", "b2", "(I)V", "d2", "c2", "", "isVisible", "a2", "(Z)V", "Luy0/C;", "Lrr/F;", "C", "Luy0/C;", "_uiState", "Luy0/Q;", "D", "Luy0/Q;", "getUiState", "()Luy0/Q;", "uiState", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C3159G extends i0 {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final C<TdBottomSheetItemUiState> _uiState;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Q<TdBottomSheetItemUiState> uiState;

    public C3159G() {
        C<TdBottomSheetItemUiState> cA = T.a(new TdBottomSheetItemUiState(0, 0, 0, null, false, 31, null));
        this._uiState = cA;
        this.uiState = cA;
    }

    public final void a2(boolean isVisible) {
        C<TdBottomSheetItemUiState> c = this._uiState;
        while (true) {
            Object value = c.getValue();
            boolean z = isVisible;
            if (c.compareAndSet(value, TdBottomSheetItemUiState.b((TdBottomSheetItemUiState) value, 0, 0, 0, null, z, 15, null))) {
                return;
            } else {
                isVisible = z;
            }
        }
    }

    public final void b2(int height) {
        C<TdBottomSheetItemUiState> c = this._uiState;
        while (true) {
            Object value = c.getValue();
            int i = height;
            if (c.compareAndSet(value, TdBottomSheetItemUiState.b((TdBottomSheetItemUiState) value, i, 0, 0, null, false, 30, null))) {
                return;
            } else {
                height = i;
            }
        }
    }

    public final void c2(int height) {
        C<TdBottomSheetItemUiState> c = this._uiState;
        while (true) {
            Object value = c.getValue();
            int i = height;
            if (c.compareAndSet(value, TdBottomSheetItemUiState.b((TdBottomSheetItemUiState) value, 0, 0, i, null, false, 27, null))) {
                return;
            } else {
                height = i;
            }
        }
    }

    public final void d2(int height) {
        C<TdBottomSheetItemUiState> c = this._uiState;
        while (true) {
            Object value = c.getValue();
            int i = height;
            if (c.compareAndSet(value, TdBottomSheetItemUiState.b((TdBottomSheetItemUiState) value, 0, i, 0, null, false, 29, null))) {
                return;
            } else {
                height = i;
            }
        }
    }

    public final void e2(b insets) {
        Intrinsics.j(insets, "insets");
        C<TdBottomSheetItemUiState> c = this._uiState;
        while (true) {
            Object value = c.getValue();
            b bVar = insets;
            if (c.compareAndSet(value, TdBottomSheetItemUiState.b((TdBottomSheetItemUiState) value, 0, 0, 0, bVar, false, 23, null))) {
                return;
            } else {
                insets = bVar;
            }
        }
    }

    public final Q<TdBottomSheetItemUiState> getUiState() {
        return this.uiState;
    }
}
