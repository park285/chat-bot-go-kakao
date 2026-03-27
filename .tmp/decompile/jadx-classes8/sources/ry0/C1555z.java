package ry0;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import c3.h;
import com.kakao.talk.application.App;
import com.kakao.talk.log.noncrash.DataStoreNonCrashException;
import d3.b;
import h3.f;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import rx0.a;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import ry0.O;
import ry0.i;

/* JADX INFO: renamed from: Yr.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DatabasePreferences.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00118F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"LYr/z;", "Lr50/d;", "<init>", "()V", "Landroid/content/Context;", "Lc3/h;", "Lh3/f;", "E", "Lkotlin/properties/ReadOnlyProperty;", "e", "(Landroid/content/Context;)Lc3/h;", "databaseDataStore", "F", "Lc3/h;", "getDataStore", "()Lc3/h;", "dataStore", "", "show", "f", "()Z", "g", "(Z)V", "isChatLogsMigrationFailed", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1555z implements d {
    public static final C1555z C;
    public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(C1555z.class, "databaseDataStore", "getDatabaseDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final ReadOnlyProperty databaseDataStore;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final h<f> dataStore;
    public static final int G;

    /* JADX INFO: renamed from: Yr.z$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: DatabasePreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.database.DatabasePreferences$isChatLogsMigrationFailed$1", f = "DatabasePreferences.kt", l = {40}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ boolean D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(boolean z, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1555z c1555z = C1555z.C;
                boolean z = this.D;
                this.C = 1;
                if (c1555z.b("chatlogs_migration_failed", z, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    static {
        C1555z c1555z = new C1555z();
        C = c1555z;
        databaseDataStore = d.b.P(c1555z, "Database_DataStore.pref", c1555z.defaultPreferencesCorruptionHandler(new Function1() { // from class: Yr.y
            public final Object invoke(Object obj) {
                return C1555z.c((CorruptionException) obj);
            }
        }), (Function1) null, (ry0.M) null, 12, (Object) null);
        dataStore = c1555z.e(App.I.a());
        G = 8;
    }

    public static final Unit c(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        InterfaceC1569i.a.a(C1560c.a.j(), new DataStoreNonCrashException("Database_DataStore.pref has corrupted and then produce emptyPreferences.", corruptionException), null, 2, null);
        return Unit.a;
    }

    public Object b(String str, boolean z, Continuation<? super Unit> continuation) {
        return d.b.n(this, str, z, continuation);
    }

    @Deprecated
    public boolean d(String str, boolean z) {
        return d.b.w(this, str, z);
    }

    public b<f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
        return d.b.r(this, function1);
    }

    public final h<f> e(Context context) {
        return (h) databaseDataStore.getValue(context, D[0]);
    }

    public final boolean f() {
        return d("chatlogs_migration_failed", false);
    }

    public final void g(boolean z) {
        i.d(d.D5.i(), (CoroutineContext) null, (O) null, new M(z, null), 3, (Object) null);
    }

    public h<f> getDataStore() {
        return dataStore;
    }

    public ReadOnlyProperty<Context, h<f>> preferencesDataStorable(String str, b<f> bVar, Function1<? super Context, ? extends List<? extends c3.f<f>>> function1, ry0.M m) {
        return d.b.O(this, str, bVar, function1, m);
    }
}
