package s90;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import ry0.C2883e;
import ry0.InterfaceC2882d;

/* JADX INFO: compiled from: PayAccountPreferenceStorageImpl.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001d\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\r\u0010\u0010\"\u0004\b\u0015\u0010\u0012R+\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R+\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\t\u0010\u0010\"\u0004\b\u001b\u0010\u0012R+\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001d\u0010\u0012R+\u0010!\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b \u0010\u0012R+\u0010$\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010\u0012R+\u0010'\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u0006("}, d2 = {"Ls90/c;", "Ls90/b;", "Lk90/d;", "storageV2", "<init>", "(Lk90/d;)V", "", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lk90/d;", "", "<set-?>", "b", "Lk90/e;", "h", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "payToken", "c", "d", "meHash", "getUuid", "m", "uuid", "e", "l", "clientUserId", "f", "loginType", "g", "k", "kakaoToken", "getSubAppUuid", "setSubAppUuid", "subAppUuid", "getSubAppToken", "setSubAppToken", "subAppToken", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c implements b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC2882d storageV2;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C2883e payToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final C2883e meHash;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final C2883e uuid;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final C2883e clientUserId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final C2883e loginType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final C2883e kakaoToken;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final C2883e subAppUuid;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final C2883e subAppToken;
    public static final /* synthetic */ KProperty<Object>[] k = {Reflection.h(new MutablePropertyReference1Impl(c.class, "payToken", "getPayToken()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(c.class, "meHash", "getMeHash()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(c.class, "uuid", "getUuid()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(c.class, "clientUserId", "getClientUserId()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(c.class, "loginType", "getLoginType()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(c.class, "kakaoToken", "getKakaoToken()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(c.class, "subAppUuid", "getSubAppUuid()Ljava/lang/String;", 0)), Reflection.h(new MutablePropertyReference1Impl(c.class, "subAppToken", "getSubAppToken()Ljava/lang/String;", 0))};

    public c(InterfaceC2882d interfaceC2882d) {
        Intrinsics.j(interfaceC2882d, "storageV2");
        this.storageV2 = interfaceC2882d;
        this.payToken = new C2883e(interfaceC2882d, "pay_token");
        this.meHash = new C2883e(interfaceC2882d, "me_hash");
        this.uuid = new C2883e(interfaceC2882d, "app_uuid");
        this.clientUserId = new C2883e(interfaceC2882d, "client_user_id");
        this.loginType = new C2883e(interfaceC2882d, "login_type");
        this.kakaoToken = new C2883e(interfaceC2882d, "kakao_token");
        this.subAppUuid = new C2883e(interfaceC2882d, "sub_app_uuid");
        this.subAppToken = new C2883e(interfaceC2882d, "sub_app_token");
    }

    @Override // s90.b
    public String a() {
        return this.clientUserId.getValue(this, k[3]);
    }

    @Override // s90.b
    public String b() {
        return this.meHash.getValue(this, k[1]);
    }

    @Override // s90.b
    public String c() {
        return this.kakaoToken.getValue(this, k[5]);
    }

    @Override // s90.b
    public void d(String str) {
        Intrinsics.j(str, "<set-?>");
        this.meHash.setValue(this, k[1], str);
    }

    @Override // s90.b
    public String e() {
        return this.loginType.getValue(this, k[4]);
    }

    @Override // s90.b
    public void f(String str) {
        Intrinsics.j(str, "<set-?>");
        this.loginType.setValue(this, k[4], str);
    }

    @Override // s90.b
    public String getUuid() {
        return this.uuid.getValue(this, k[2]);
    }

    @Override // s90.b
    public String h() {
        return this.payToken.getValue(this, k[0]);
    }

    @Override // s90.b
    public Object i(Continuation<? super Unit> continuation) {
        Object objH = this.storageV2.h("pay_token", null, continuation);
        return objH == rx0.a.f() ? objH : Unit.a;
    }

    @Override // s90.b
    public void j(String str) {
        Intrinsics.j(str, "<set-?>");
        this.payToken.setValue(this, k[0], str);
    }

    @Override // s90.b
    public void k(String str) {
        Intrinsics.j(str, "<set-?>");
        this.kakaoToken.setValue(this, k[5], str);
    }

    @Override // s90.b
    public void l(String str) {
        Intrinsics.j(str, "<set-?>");
        this.clientUserId.setValue(this, k[3], str);
    }

    @Override // s90.b
    public void m(String str) {
        Intrinsics.j(str, "<set-?>");
        this.uuid.setValue(this, k[2], str);
    }
}
