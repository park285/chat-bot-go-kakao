package Mq;

import com.kakao.talk.core.net.okhttp.exception.IllegalCHeaderException;
import com.kakao.talk.core.net.okhttp.exception.IllegalKakaoHeaderException;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.m;

/* JADX INFO: compiled from: TalkResponseValidHeaderInterceptor.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LMq/i;", "Lokhttp3/Interceptor;", "", "useCHeader", "useKakaoHeader", "Lkotlin/Function0;", "isWifi", "<init>", "(ZZLkotlin/jvm/functions/Function0;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "a", "Z", "b", "c", "Lkotlin/jvm/functions/Function0;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class i implements Interceptor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean useCHeader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean useKakaoHeader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function0<Boolean> isWifi;

    public i(boolean z, boolean z2, Function0<Boolean> function0) {
        this.useCHeader = z;
        this.useKakaoHeader = z2;
        this.isWifi = function0;
    }

    public Response intercept(Interceptor.Chain chain) throws IllegalCHeaderException, IllegalKakaoHeaderException {
        Function0<Boolean> function0;
        String strHeader$default;
        Intrinsics.j(chain, "chain");
        Request.a aVarNewBuilder = chain.request().newBuilder();
        String string = UUID.randomUUID().toString();
        Intrinsics.i(string, "toString(...)");
        if (this.useCHeader) {
            aVarNewBuilder.g("C", string);
        }
        Response responseProceed = chain.proceed(aVarNewBuilder.b());
        if (this.useCHeader && (strHeader$default = Response.header$default(responseProceed, "C", (String) null, 2, (Object) null)) != null && !StringsKt__StringsKt.z0(strHeader$default) && !Intrinsics.e(string, strHeader$default)) {
            try {
                m mVarBody = responseProceed.body();
                if (mVarBody != null) {
                    mVarBody.close();
                }
                Unit unit = Unit.a;
            } catch (Throwable unused) {
            }
            throw new IllegalCHeaderException(string, strHeader$default);
        }
        if (this.useKakaoHeader && (function0 = this.isWifi) != null && ((Boolean) function0.invoke()).booleanValue()) {
            String strHeader$default2 = Response.header$default(responseProceed, "Kakao", (String) null, 2, (Object) null);
            if (strHeader$default2 == null) {
                strHeader$default2 = Response.header$default(responseProceed, "kakao", (String) null, 2, (Object) null);
            }
            if (!Intrinsics.e("Talk", strHeader$default2)) {
                try {
                    m mVarBody2 = responseProceed.body();
                    if (mVarBody2 != null) {
                        mVarBody2.close();
                    }
                    Unit unit2 = Unit.a;
                } catch (Throwable unused2) {
                }
                throw new IllegalKakaoHeaderException();
            }
        }
        return responseProceed;
    }
}
