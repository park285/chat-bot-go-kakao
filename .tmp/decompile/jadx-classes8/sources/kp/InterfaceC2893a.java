package kp;

import ZB0.f;
import ZB0.t;
import com.kakao.talk.commerce.api.MiniWebBannerItem;
import com.kakao.talk.commerce.api.response.ShopperConfig;
import com.kakao.talk.commerce.util.CommerceShopperTabBadgeHelper;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: kp.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceApiService.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H§@¢\u0006\u0004\b\u0006\u0010\u0004J\u001a\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\b\u001a\u00020\u0007H§@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkp/a;", "", "Lcom/kakao/talk/commerce/util/CommerceShopperTabBadgeHelper$ShopperBadgeJsonData;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kakao/talk/commerce/api/MiniWebBannerItem;", "c", "", "lastShownId", "Lcom/kakao/talk/commerce/api/response/ShopperConfig;", "b", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC2893a {
    @f("/shoppingtab/api/reddot/schedules")
    Object a(Continuation<? super CommerceShopperTabBadgeHelper.ShopperBadgeJsonData> continuation);

    @f("shoppingtab/api/v2/config")
    Object b(@t("bannerUid") long j, Continuation<? super ShopperConfig> continuation);

    @f("/gift/v1/search-ads/mini-web-views/recommends/images")
    Object c(Continuation<? super MiniWebBannerItem> continuation);
}
