package h3;

import Z40.a;
import c3.h;
import h3.f;
import h3.i;
import kotlin.Metadata;

/* JADX INFO: compiled from: TdDebugPreferences.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0011¨\u0006\u0013"}, d2 = {"Lor/d;", "", "<init>", "()V", "Lr50/d;", "b", "Lr50/d;", "getDataStorable", "()Lr50/d;", "dataStorable", "Lc3/h;", "Lh3/f;", "a", "()Lc3/h;", "dataStore", "LZ40/a;", "", "()LZ40/a;", "enableTdComponentTintOverlay", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final r50.d dataStorable = null;
    public static final int c = 8;

    public final h<f> a() {
        r50.d dVar = dataStorable;
        if (dVar != null) {
            return dVar.getDataStore();
        }
        return null;
    }

    public final a<Boolean> b() {
        return C3037c.b(a(), i.a("enable_td_component_tint_overlay"), false);
    }
}
