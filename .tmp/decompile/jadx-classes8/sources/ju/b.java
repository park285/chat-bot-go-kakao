package ju;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import c3.h;
import com.kakao.talk.application.App;
import com.kakao.talk.drawer.error.DrawerNonCrashException;
import h3.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.M;
import uy0.g;

/* JADX INFO: compiled from: DrawerFaceGroupBadgeStateDataStore.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\f\u0010\u0007J\u0018\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\r\u0010\u000bR%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lju/b;", "Lr50/d;", "<init>", "()V", "Luy0/g;", "", "e", "()Luy0/g;", "clicked", "", "h", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "f", "i", "Landroid/content/Context;", "Lc3/h;", "Lh3/f;", "E", "Lkotlin/properties/ReadOnlyProperty;", "d", "(Landroid/content/Context;)Lc3/h;", "dataStore", "F", "Lc3/h;", "getDataStore", "()Lc3/h;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b implements d {
    public static final b C;
    public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(b.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final ReadOnlyProperty dataStore;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final h<f> dataStore;
    public static final int G;

    static {
        b bVar = new b();
        C = bVar;
        dataStore = d.b.P(bVar, "FaceGroupBadgeStateDataStore.pref", bVar.defaultPreferencesCorruptionHandler(new Function1() { // from class: ju.a
            public final Object invoke(Object obj) {
                return b.b((CorruptionException) obj);
            }
        }), (Function1) null, (M) null, 12, (Object) null);
        dataStore = bVar.d(App.I.a());
        G = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        InterfaceC1569i.a.a(C1560c.a.j(), new DrawerNonCrashException("FaceGroupBadgeStateDataStore.pref has corrupted and then produce emptyPreferences.", corruptionException), null, 2, null);
        return Unit.a;
    }

    private final h<f> d(Context context) {
        return (h) dataStore.getValue(context, D[0]);
    }

    public g<Boolean> c(String str) {
        return d.b.v(this, str);
    }

    public d3.b<f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
        return d.b.r(this, function1);
    }

    public final g<Boolean> e() {
        return c("key_chat_plus_item_clicked");
    }

    public final g<Boolean> f() {
        return c("key_home_side_menu_clicked");
    }

    public Object g(String str, boolean z, Continuation<? super Unit> continuation) {
        return d.b.V(this, str, z, continuation);
    }

    public h<f> getDataStore() {
        return dataStore;
    }

    public final Object h(boolean z, Continuation<? super Unit> continuation) {
        Object objG = g("key_chat_plus_item_clicked", z, continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public final Object i(boolean z, Continuation<? super Unit> continuation) {
        Object objG = g("key_home_side_menu_clicked", z, continuation);
        return objG == rx0.a.f() ? objG : Unit.a;
    }

    public ReadOnlyProperty<Context, h<f>> preferencesDataStorable(String str, d3.b<f> bVar, Function1<? super Context, ? extends List<? extends c3.f<f>>> function1, M m) {
        return d.b.O(this, str, bVar, function1, m);
    }
}
