package ry0;

import Ry0.b;
import c3.h;
import com.kakaopay.account.sdk.login.data.model.PayIndependenceTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PayKakaoTokenEntity;
import com.kakaopay.account.sdk.login.data.model.PayTokenEntity;
import h3.f;
import iy0.s;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import s90.a;
import zl0.e;

/* JADX INFO: renamed from: k90.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountPreferenceStorageV2Impl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 \u001c2\u00020\u0001:\u0001(B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0096@¢\u0006\u0004\b\u0010\u0010\u000fJ\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0011\u0010\u0015\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0096@¢\u0006\u0004\b\u001a\u0010\u000fJ\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u0014J\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u0016J\"\u0010 \u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0016¢\u0006\u0004\b&\u0010\u0016J\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010\u0016J\u000f\u0010)\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010\u0016R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010*R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lk90/i;", "Lk90/d;", "Lc3/h;", "Lh3/f;", "preferences", "Ls90/a;", "crypto", "<init>", "(Lc3/h;Ls90/a;)V", "Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;", "token", "", "p", "(Lcom/kakaopay/account/sdk/login/data/model/PayIndependenceTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "j", "", "type", "f", "(Ljava/lang/String;)V", "e", "()Ljava/lang/String;", "Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;", "n", "(Lcom/kakaopay/account/sdk/login/data/model/PayKakaoTokenEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "meHash", "d", "b", "key", "value", "h", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "()V", "m", "g", "a", "s", "Lc3/h;", "Ls90/a;", "Lk90/c;", "c", "Lk90/c;", "lockDelegate", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C2888i implements InterfaceC2882d {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final h<f> preferences;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a crypto;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C2878c lockDelegate;

    public C2888i(h<f> hVar, a aVar) {
        Intrinsics.j(hVar, "preferences");
        Intrinsics.j(aVar, "crypto");
        this.preferences = hVar;
        this.crypto = aVar;
        this.lockDelegate = new C2878c(hVar, aVar, new ConcurrentHashMap());
    }

    public static final String t(C2888i c2888i) {
        return c2888i.s();
    }

    public static final String u(C2888i c2888i) {
        return c2888i.s();
    }

    public static final String v(Ref.ObjectRef objectRef, String str) {
        if (str == null || StringsKt__StringsKt.z0(str)) {
            return null;
        }
        e eVar = e.a;
        b bVarG = eVar.g();
        bVarG.a();
        PayIndependenceTokenEntity.Companion companion = PayIndependenceTokenEntity.INSTANCE;
        objectRef.C = PayIndependenceTokenEntity.c((PayIndependenceTokenEntity) bVarG.c(companion.serializer(), str), null, new PayTokenEntity("", 0L), null, false, false, null, 61, null);
        b bVarG2 = eVar.g();
        Object obj = objectRef.C;
        bVarG2.a();
        return bVarG2.b(companion.serializer(), obj);
    }

    @Override // ry0.InterfaceC2882d
    public String a() {
        return this.lockDelegate.l("client_user_id", new Function0() { // from class: k90.h
            public final Object invoke() {
                return C2888i.u(this.C);
            }
        });
    }

    @Override // ry0.InterfaceC2882d
    public String b() {
        return this.lockDelegate.h("me_hash");
    }

    @Override // ry0.InterfaceC2882d
    public void d(String meHash) {
        this.lockDelegate.o("me_hash", meHash);
    }

    @Override // ry0.InterfaceC2882d
    public String e() {
        String strH = this.lockDelegate.h("login_type");
        if (strH == null || StringsKt__StringsKt.z0(strH)) {
            return null;
        }
        return strH;
    }

    @Override // ry0.InterfaceC2882d
    public void f(String type) {
        this.lockDelegate.o("login_type", type);
    }

    @Override // ry0.InterfaceC2882d
    public void g() {
        this.lockDelegate.o("client_user_id", null);
    }

    @Override // ry0.InterfaceC2882d
    public Object h(String str, String str2, Continuation<? super Unit> continuation) {
        this.lockDelegate.o(str, str2);
        return Unit.a;
    }

    @Override // ry0.InterfaceC2882d
    public Object i(Continuation<? super PayIndependenceTokenEntity> continuation) {
        String strH = this.lockDelegate.h("pay_token");
        if (strH == null || StringsKt__StringsKt.z0(strH)) {
            return null;
        }
        b bVarG = e.a.g();
        bVarG.a();
        return (PayIndependenceTokenEntity) bVarG.c(PayIndependenceTokenEntity.INSTANCE.serializer(), strH);
    }

    @Override // ry0.InterfaceC2882d
    public Object j(Continuation<? super PayIndependenceTokenEntity> continuation) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        this.lockDelegate.p("pay_token", new Function1() { // from class: k90.f
            public final Object invoke(Object obj) {
                return C2888i.v(objectRef, (String) obj);
            }
        });
        return objectRef.C;
    }

    @Override // ry0.InterfaceC2882d
    public Object k(Continuation<? super PayKakaoTokenEntity> continuation) {
        String strH = this.lockDelegate.h("kakao_token");
        if (strH == null || StringsKt__StringsKt.z0(strH)) {
            return null;
        }
        b bVarG = e.a.g();
        bVarG.a();
        return (PayKakaoTokenEntity) bVarG.c(PayKakaoTokenEntity.INSTANCE.serializer(), strH);
    }

    @Override // ry0.InterfaceC2882d
    public void l() {
        this.lockDelegate.o("app_uuid", null);
    }

    @Override // ry0.InterfaceC2882d
    public String m() {
        return this.lockDelegate.l("app_uuid", new Function0() { // from class: k90.g
            public final Object invoke() {
                return C2888i.t(this.C);
            }
        });
    }

    @Override // ry0.InterfaceC2882d
    public Object n(PayKakaoTokenEntity payKakaoTokenEntity, Continuation<? super Unit> continuation) {
        String strB;
        if (payKakaoTokenEntity != null) {
            b bVarG = e.a.g();
            bVarG.a();
            strB = bVarG.b(PayKakaoTokenEntity.INSTANCE.serializer(), payKakaoTokenEntity);
        } else {
            strB = null;
        }
        this.lockDelegate.o("kakao_token", strB);
        return Unit.a;
    }

    @Override // ry0.InterfaceC2882d
    public Object o(String str, Continuation<? super String> continuation) {
        String strH = this.lockDelegate.h(str);
        return strH == null ? "" : strH;
    }

    @Override // ry0.InterfaceC2882d
    public Object p(PayIndependenceTokenEntity payIndependenceTokenEntity, Continuation<? super Unit> continuation) {
        String strB;
        if (payIndependenceTokenEntity != null) {
            b bVarG = e.a.g();
            bVarG.a();
            strB = bVarG.b(PayIndependenceTokenEntity.INSTANCE.serializer(), payIndependenceTokenEntity);
        } else {
            strB = null;
        }
        this.lockDelegate.o("pay_token", strB);
        return Unit.a;
    }

    public final String s() {
        String string = UUID.randomUUID().toString();
        Intrinsics.i(string, "toString(...)");
        return s.S(string, "-", "", false, 4, (Object) null);
    }
}
