package W80;

import W80.PayAccountSwitchingCheckConditionEntity;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthConfirmResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAuthRequestResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingAvailabilityResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingCheckConditionResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingDisplayIdResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingRequestResponse;
import com.kakaopay.account.sameci.switching.data.PayAccountSwitchingUnmaskExistIdResponse;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PayAccountSwitchingMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;", "LW80/a;", "a", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingDisplayIdResponse;)LW80/a;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;", "LW80/e;", "f", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse;)LW80/e;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;", "LW80/e$a;", "e", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingCheckConditionResponse$NotAvailableService;)LW80/e$a;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAvailabilityResponse;", "LW80/d;", "d", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAvailabilityResponse;)LW80/d;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAuthConfirmResponse;", "LW80/b;", "b", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAuthConfirmResponse;)LW80/b;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAuthRequestResponse;", "LW80/c;", "c", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingAuthRequestResponse;)LW80/c;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingRequestResponse;", "LW80/i;", "h", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingRequestResponse;)LW80/i;", "Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;", "LW80/f;", "g", "(Lcom/kakaopay/account/sameci/switching/data/PayAccountSwitchingUnmaskExistIdResponse;)LW80/f;", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g {
    public static final AccountSwitchingDisplayIdEntity a(PayAccountSwitchingDisplayIdResponse payAccountSwitchingDisplayIdResponse) {
        Intrinsics.j(payAccountSwitchingDisplayIdResponse, "<this>");
        return new AccountSwitchingDisplayIdEntity(payAccountSwitchingDisplayIdResponse.getFromAccountDisplayId(), payAccountSwitchingDisplayIdResponse.getFromAccountProfileUrl(), payAccountSwitchingDisplayIdResponse.getToAccountDisplayId(), payAccountSwitchingDisplayIdResponse.getToAccountProfileUrl(), payAccountSwitchingDisplayIdResponse.getIsKakaoForceDeactivated());
    }

    public static final PayAccountSwitchingAuthConfirmEntity b(PayAccountSwitchingAuthConfirmResponse payAccountSwitchingAuthConfirmResponse) {
        Intrinsics.j(payAccountSwitchingAuthConfirmResponse, "<this>");
        return new PayAccountSwitchingAuthConfirmEntity(payAccountSwitchingAuthConfirmResponse.getResult());
    }

    public static final PayAccountSwitchingAuthRequestEntity c(PayAccountSwitchingAuthRequestResponse payAccountSwitchingAuthRequestResponse) {
        Intrinsics.j(payAccountSwitchingAuthRequestResponse, "<this>");
        return new PayAccountSwitchingAuthRequestEntity(payAccountSwitchingAuthRequestResponse.getAuthTransactionId());
    }

    public static final PayAccountSwitchingAvailabilityEntity d(PayAccountSwitchingAvailabilityResponse payAccountSwitchingAvailabilityResponse) {
        Intrinsics.j(payAccountSwitchingAvailabilityResponse, "<this>");
        return new PayAccountSwitchingAvailabilityEntity(payAccountSwitchingAvailabilityResponse.getCanSwitch());
    }

    public static final PayAccountSwitchingCheckConditionEntity.NotAvailableServiceEntity e(PayAccountSwitchingCheckConditionResponse.NotAvailableService notAvailableService) {
        Intrinsics.j(notAvailableService, "<this>");
        String serviceCode = notAvailableService.getServiceCode();
        String serviceName = notAvailableService.getServiceName();
        String reason = notAvailableService.getReason();
        String solution = notAvailableService.getSolution();
        if (solution == null) {
            solution = "";
        }
        return new PayAccountSwitchingCheckConditionEntity.NotAvailableServiceEntity(serviceCode, serviceName, reason, solution, notAvailableService.getLinkUrl(), notAvailableService.getLinkText());
    }

    public static final PayAccountSwitchingCheckConditionEntity f(PayAccountSwitchingCheckConditionResponse payAccountSwitchingCheckConditionResponse) {
        Intrinsics.j(payAccountSwitchingCheckConditionResponse, "<this>");
        boolean enableQuickSwitch = payAccountSwitchingCheckConditionResponse.getEnableQuickSwitch();
        List<PayAccountSwitchingCheckConditionResponse.NotAvailableService> listC = payAccountSwitchingCheckConditionResponse.c();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(e((PayAccountSwitchingCheckConditionResponse.NotAvailableService) it.next()));
        }
        return new PayAccountSwitchingCheckConditionEntity(enableQuickSwitch, arrayList);
    }

    public static final PayAccountSwitchingExistAccountEntity g(PayAccountSwitchingUnmaskExistIdResponse payAccountSwitchingUnmaskExistIdResponse) {
        Object objB;
        Intrinsics.j(payAccountSwitchingUnmaskExistIdResponse, "<this>");
        LocalDateTime localDateTime = LocalDateTime.parse(payAccountSwitchingUnmaskExistIdResponse.getLastAccessAt(), DateTimeFormatter.ISO_DATE_TIME);
        try {
            Result.Companion companion = Result.D;
            objB = Result.b(localDateTime.format(DateTimeFormatter.ofPattern("yyyy. MM. dd HH:mm")));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (Result.e(objB) != null) {
            objB = "";
        }
        String str = (String) objB;
        String displayId = payAccountSwitchingUnmaskExistIdResponse.getDisplayId();
        Intrinsics.g(str);
        return new PayAccountSwitchingExistAccountEntity(displayId, str);
    }

    public static final PayAccountSwitchingRequestEntity h(PayAccountSwitchingRequestResponse payAccountSwitchingRequestResponse) {
        Intrinsics.j(payAccountSwitchingRequestResponse, "<this>");
        return new PayAccountSwitchingRequestEntity(payAccountSwitchingRequestResponse.getResult());
    }
}
