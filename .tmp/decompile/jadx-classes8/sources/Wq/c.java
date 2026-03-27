package Wq;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import c3.h;
import h3.f;
import h3.i;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import ry0.M;

/* JADX INFO: compiled from: PickerPreferences.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\f\u0010\r\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016¨\u0006\u001c"}, d2 = {"LWq/c;", "Lr50/d;", "<init>", "()V", "Landroid/content/Context;", "Lc3/h;", "Lh3/f;", "E", "Lkotlin/properties/ReadOnlyProperty;", "c", "(Landroid/content/Context;)Lc3/h;", "dataStore", "F", "Lc3/h;", "getDataStore", "()Lc3/h;", "getDataStore$annotations", "LZ40/a;", "", "G", "Lkotlin/Lazy;", "e", "()LZ40/a;", "switchBannerStateMap", "H", "d", "recentSharedIds", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements d {
    public static final c C;
    public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(c.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final ReadOnlyProperty dataStore;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final h<f> dataStore;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final Lazy switchBannerStateMap;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static final Lazy recentSharedIds;
    public static final int I;

    /* JADX INFO: compiled from: PickerPreferences.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"LWq/c$a;", "", "<init>", "()V", "Lh3/f$a;", "", "b", "()Lh3/f$a;", "switchBannerStateMap", "a", "recentSharedIds", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static final a a = new a();

        public final f.a<String> a() {
            return i.g("recent_shared_ids");
        }

        public final f.a<String> b() {
            return i.g("picker_switch_banner_state_map");
        }
    }

    static {
        c cVar = new c();
        C = cVar;
        dataStore = d.b.P(cVar, "Picker_DataStore.pref", (d3.b) null, (Function1) null, (M) null, 14, (Object) null);
        dataStore = cVar.c(Kp.c.b(Kp.b.a));
        switchBannerStateMap = LazyKt__LazyJVMKt.b(new Function0() { // from class: Wq.a
            public final Object invoke() {
                return c.g();
            }
        });
        recentSharedIds = LazyKt__LazyJVMKt.b(new Function0() { // from class: Wq.b
            public final Object invoke() {
                return c.f();
            }
        });
        I = 8;
    }

    private final h<f> c(Context context) {
        return (h) dataStore.getValue(context, D[0]);
    }

    public static final Z40.a f() {
        return Z40.d.l(C.getDataStore(), a.a.a(), "");
    }

    public static final Z40.a g() {
        return Z40.d.l(C.getDataStore(), a.a.b(), "");
    }

    public final Z40.a<String> d() {
        return (Z40.a) recentSharedIds.getValue();
    }

    public d3.b<f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
        return d.b.r(this, function1);
    }

    public final Z40.a<String> e() {
        return (Z40.a) switchBannerStateMap.getValue();
    }

    public h<f> getDataStore() {
        return dataStore;
    }

    public ReadOnlyProperty<Context, h<f>> preferencesDataStorable(String str, d3.b<f> bVar, Function1<? super Context, ? extends List<? extends c3.f<f>>> function1, M m) {
        return d.b.O(this, str, bVar, function1, m);
    }
}
