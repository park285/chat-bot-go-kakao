package Ro;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatBotServiceInfoUiModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\n\u0010\u0010¨\u0006\u0011"}, d2 = {"LRo/k;", "LRo/e;", "", "serviceInfoText", "partnershipInquiryText", "Lkotlin/Function0;", "", "onClickChatBotServiceInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k extends e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String serviceInfoText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String partnershipInquiryText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function0<Unit> onClickChatBotServiceInfo;

    public k(String str, String str2, Function0<Unit> function0) {
        Intrinsics.j(str, "serviceInfoText");
        Intrinsics.j(str2, "partnershipInquiryText");
        Intrinsics.j(function0, "onClickChatBotServiceInfo");
        this.serviceInfoText = str;
        this.partnershipInquiryText = str2;
        this.onClickChatBotServiceInfo = function0;
    }

    public final Function0<Unit> a() {
        return this.onClickChatBotServiceInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPartnershipInquiryText() {
        return this.partnershipInquiryText;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getServiceInfoText() {
        return this.serviceInfoText;
    }
}
