package ry0;

import android.content.Context;
import androidx.datastore.core.CorruptionException;
import c3.h;
import com.kakao.talk.application.App;
import com.kakao.talk.drawer.error.DrawerNonCrashException;
import h3.f;
import java.time.Instant;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.A;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import r50.d;
import ry0.C1560c;
import ry0.InterfaceC1569i;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: Vt.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaPreference.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\"\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0004\b\r\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u000f\u0010\bJ\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0011\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0018\u0010\bJ\u0018\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0019\u0010\bJ\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u001b\u0010\bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0003R%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040)8\u0006¢\u0006\f\n\u0004\b\u0018\u0010*\u001a\u0004\b+\u0010,R$\u00101\u001a\u00020.2\u0006\u0010\n\u001a\u00020.8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b/\u00100R\"\u00106\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u00102\u001a\u0004\b3\u00104\"\u0004\b \u00105R\u001f\u00108\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0)8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b7\u0010,R\u001f\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0)8\u0006¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b:\u0010,R\u001f\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040)8\u0006¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b=\u0010,R\u001f\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040)8\u0006¢\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b@\u0010,R\u001f\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130)8\u0006¢\u0006\f\n\u0004\bB\u0010*\u001a\u0004\bC\u0010,R\u001f\u0010G\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040)8\u0006¢\u0006\f\n\u0004\bE\u0010*\u001a\u0004\bF\u0010,R\u001f\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040)8\u0006¢\u0006\f\n\u0004\bH\u0010*\u001a\u0004\bI\u0010,R\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040)8\u0006¢\u0006\f\n\u0004\bK\u0010*\u001a\u0004\bL\u0010,R\u001f\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040)8\u0006¢\u0006\f\n\u0004\bN\u0010*\u001a\u0004\bO\u0010,R\u0017\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00130Q8F¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006U"}, d2 = {"LVt/g;", "Lr50/d;", "<init>", "()V", "", "enabled", "", "C", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "value", "J", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H", "hide", "F", "D", "t", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "message", "I", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isVisible", "G", "B", "target", "A", "z", "Landroid/content/Context;", "Lc3/h;", "Lh3/f;", "E", "Lkotlin/properties/ReadOnlyProperty;", "g", "(Landroid/content/Context;)Lc3/h;", "expiringMediaDataStore", "Lc3/h;", "getDataStore", "()Lc3/h;", "dataStore", "Luy0/g;", "Luy0/g;", "h", "()Luy0/g;", "expiringMediaEnabled", "", "o", "()I", "lastNotificationSecond", "Z", "j", "()Z", "(Z)V", "hasNewAlarm", "p", "lastNotificationTime", "K", "m", "lastCollectedTime", "L", "k", "hideAlertDialog", "M", "i", "expiringMediaNotificationEnabled", "N", "n", "lastMessage", "O", "l", "infoVisibility", "P", "u", "isHide", "Q", "e", "debugTarget", "R", "f", "debugVisibleChatRoom", "", "r", "()Ljava/util/Set;", "migrationKeySet", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1155g implements d {
    public static final C1155g C;
    public static final /* synthetic */ KProperty<Object>[] D = {Reflection.m(new PropertyReference2Impl(C1155g.class, "expiringMediaDataStore", "getExpiringMediaDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public static final ReadOnlyProperty expiringMediaDataStore;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final h<f> dataStore;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public static final g<Boolean> expiringMediaEnabled;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public static int lastNotificationSecond;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public static boolean hasNewAlarm;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final g<Long> lastNotificationTime;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    public static final g<Long> lastCollectedTime;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final g<Boolean> hideAlertDialog;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public static final g<Boolean> expiringMediaNotificationEnabled;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public static final g<String> lastMessage;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public static final g<Boolean> infoVisibility;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public static final g<Boolean> isHide;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    public static final g<Boolean> debugTarget;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    public static final g<Boolean> debugVisibleChatRoom;
    public static final int S;

    /* JADX INFO: renamed from: Vt.g$a */
    /* JADX INFO: compiled from: ExpiringMediaPreference.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaPreference", f = "ExpiringMediaPreference.kt", l = {131}, m = "isExpiringMediaNotificationEnabled")
    public static final class a extends ContinuationImpl {
        public Object C;
        public /* synthetic */ Object D;
        public int F;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.D = obj;
            this.F |= Integer.MIN_VALUE;
            return C1155g.this.t(this);
        }
    }

    /* JADX INFO: renamed from: Vt.g$b */
    /* JADX INFO: compiled from: ExpiringMediaPreference.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaPreference$lastNotificationTime$1", f = "ExpiringMediaPreference.kt", l = {}, m = "invokeSuspend")
    public static final class b extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Long l, Continuation<? super Unit> continuation) {
            return create(l, continuation).invokeSuspend(Unit.a);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(continuation);
            bVar.D = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            Long l = (Long) this.D;
            C1155g c1155g = C1155g.C;
            C1155g.lastNotificationSecond = (int) Instant.ofEpochMilli(l != null ? l.longValue() : 0L).getEpochSecond();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: Vt.g$c, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaPreference.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ExpiringMediaPreference$removeAllPreferences$1", f = "ExpiringMediaPreference.kt", l = {125}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;

        public M(Continuation<? super M> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1155g c1155g = C1155g.C;
                Set<String> setE = A.e();
                this.C = 1;
                if (c1155g.y(setE, this) == objF) {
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
        C1155g c1155g = new C1155g();
        C = c1155g;
        expiringMediaDataStore = d.b.P(c1155g, "ExpiringMediaDataStore.pref", c1155g.defaultPreferencesCorruptionHandler(new Function1() { // from class: Vt.f
            public final Object invoke(Object obj) {
                return C1155g.c((CorruptionException) obj);
            }
        }), (Function1) null, (ry0.M) null, 12, (Object) null);
        dataStore = c1155g.g(App.I.a());
        expiringMediaEnabled = c1155g.d("key_expiring_media_enabled");
        lastNotificationTime = i.e0(c1155g.q("key_last_notification_time"), new b(null));
        lastCollectedTime = c1155g.q("key_last_collected_time");
        hideAlertDialog = c1155g.d("key_hide_alert_dialog");
        expiringMediaNotificationEnabled = c1155g.d("key_expiring_media_notification_enabled");
        lastMessage = c1155g.s("key_last_message");
        infoVisibility = c1155g.d("key_info_visibility");
        isHide = c1155g.d("key_expiring_media_chat_room_hide");
        debugTarget = c1155g.d("key_debug_target");
        debugVisibleChatRoom = c1155g.d("key_debug_visible_chat_room");
        S = 8;
    }

    public static final Unit c(CorruptionException corruptionException) {
        Intrinsics.j(corruptionException, "it");
        InterfaceC1569i.a.a(C1560c.a.j(), new DrawerNonCrashException("ExpiringMediaDataStore.pref has corrupted and then produce emptyPreferences.", corruptionException), null, 2, null);
        return Unit.a;
    }

    public final Object A(boolean z, Continuation<? super Unit> continuation) {
        Object objX = x("key_debug_target", z, continuation);
        return objX == rx0.a.f() ? objX : Unit.a;
    }

    public final Object B(boolean z, Continuation<? super Unit> continuation) {
        Object objX = x("key_expiring_media_chat_room_hide", z, continuation);
        return objX == rx0.a.f() ? objX : Unit.a;
    }

    public final Object C(boolean z, Continuation<? super Unit> continuation) {
        Object objX = x("key_expiring_media_enabled", z, continuation);
        return objX == rx0.a.f() ? objX : Unit.a;
    }

    public final Object D(boolean z, Continuation<? super Unit> continuation) {
        Object objX = x("key_expiring_media_notification_enabled", z, continuation);
        return objX == rx0.a.f() ? objX : Unit.a;
    }

    public final void E(boolean z) {
        hasNewAlarm = z;
    }

    public final Object F(boolean z, Continuation<? super Unit> continuation) {
        Object objX = x("key_hide_alert_dialog", z, continuation);
        return objX == rx0.a.f() ? objX : Unit.a;
    }

    public final Object G(boolean z, Continuation<? super Unit> continuation) {
        Object objX = x("key_info_visibility", z, continuation);
        return objX == rx0.a.f() ? objX : Unit.a;
    }

    public final Object H(long j, Continuation<? super Unit> continuation) {
        Object objV = v("key_last_collected_time", j, continuation);
        return objV == rx0.a.f() ? objV : Unit.a;
    }

    public final Object I(String str, Continuation<? super Unit> continuation) {
        Object objW = w("key_last_message", str, continuation);
        return objW == rx0.a.f() ? objW : Unit.a;
    }

    public final Object J(long j, Continuation<? super Unit> continuation) {
        Object objV = v("key_last_notification_time", j, continuation);
        return objV == rx0.a.f() ? objV : Unit.a;
    }

    public g<Boolean> d(String str) {
        return d.b.v(this, str);
    }

    public d3.b<f> defaultPreferencesCorruptionHandler(Function1<? super CorruptionException, Unit> function1) {
        return d.b.r(this, function1);
    }

    public final g<Boolean> e() {
        return debugTarget;
    }

    public final g<Boolean> f() {
        return debugVisibleChatRoom;
    }

    public final h<f> g(Context context) {
        return (h) expiringMediaDataStore.getValue(context, D[0]);
    }

    public h<f> getDataStore() {
        return dataStore;
    }

    public final g<Boolean> h() {
        return expiringMediaEnabled;
    }

    public final g<Boolean> i() {
        return expiringMediaNotificationEnabled;
    }

    public final boolean j() {
        return hasNewAlarm;
    }

    public final g<Boolean> k() {
        return hideAlertDialog;
    }

    public final g<Boolean> l() {
        return infoVisibility;
    }

    public final g<Long> m() {
        return lastCollectedTime;
    }

    public final g<String> n() {
        return lastMessage;
    }

    public final int o() {
        return lastNotificationSecond;
    }

    public final g<Long> p() {
        return lastNotificationTime;
    }

    public ReadOnlyProperty<Context, h<f>> preferencesDataStorable(String str, d3.b<f> bVar, Function1<? super Context, ? extends List<? extends c3.f<f>>> function1, ry0.M m) {
        return d.b.O(this, str, bVar, function1, m);
    }

    public g<Long> q(String str) {
        return d.b.G(this, str);
    }

    public final Set<String> r() {
        return A.j(new String[]{"key_expiring_media_enabled", "key_last_notification_time", "key_last_collected_time", "key_hide_alert_dialog", "key_expiring_media_notification_enabled", "key_info_visibility", "key_last_message", "key_debug_target"});
    }

    public g<String> s(String str) {
        return d.b.J(this, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(kotlin.coroutines.Continuation<? super java.lang.Boolean> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ry0.C1155g.a
            if (r0 == 0) goto L13
            r0 = r5
            Vt.g$a r0 = (ry0.C1155g.a) r0
            int r1 = r0.F
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.F = r1
            goto L18
        L13:
            Vt.g$a r0 = new Vt.g$a
            r0.<init>(r5)
        L18:
            java.lang.Object r4 = r0.D
            java.lang.Object r5 = rx0.a.f()
            int r1 = r0.F
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2d
            java.lang.Object r5 = r0.C
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            kotlin.ResultKt.b(r4)
            goto L4a
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.b(r4)
            uy0.g<java.lang.Boolean> r4 = ry0.C1155g.expiringMediaNotificationEnabled
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r2)
            r0.C = r1
            r0.F = r2
            java.lang.Object r4 = uy0.i.I(r4, r0)
            if (r4 != r5) goto L49
            return r5
        L49:
            r5 = r1
        L4a:
            if (r4 != 0) goto L4d
            return r5
        L4d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1155g.t(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final g<Boolean> u() {
        return isHide;
    }

    public Object v(String str, long j, Continuation<? super Unit> continuation) {
        return d.b.T(this, str, j, continuation);
    }

    public Object w(String str, String str2, Continuation<? super Unit> continuation) {
        return d.b.U(this, str, str2, continuation);
    }

    public Object x(String str, boolean z, Continuation<? super Unit> continuation) {
        return d.b.V(this, str, z, continuation);
    }

    public Object y(Set<String> set, Continuation<? super Unit> continuation) {
        return d.b.b0(this, set, continuation);
    }

    public final void z() {
        i.f((CoroutineContext) null, new M(null), 1, (Object) null);
    }
}
