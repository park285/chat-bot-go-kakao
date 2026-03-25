package L80;

import O80.SameCiAccountAuthRequestEntity;
import O80.SameCiAccountCheckEntity;
import O80.SameCiSignupLimitEntity;
import com.kakaopay.account.sameci.data.response.SameCiAccountAuthRequestResponse;
import com.kakaopay.account.sameci.data.response.SameCiAccountCheckResponse;
import com.kakaopay.account.sameci.data.response.SameCiAccountMeItemResponse;
import com.kakaopay.account.sameci.data.response.SameCiAccountMeResponse;
import com.kakaopay.account.sameci.data.response.SameCiSignupLimitResponse;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeItemEntity;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SameCiMapper.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakaopay/account/sameci/data/response/SameCiAccountCheckResponse;", "LO80/b;", "c", "(Lcom/kakaopay/account/sameci/data/response/SameCiAccountCheckResponse;)LO80/b;", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "e", "(Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeResponse;)Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeItemResponse;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeItemEntity;", "f", "(Lcom/kakaopay/account/sameci/data/response/SameCiAccountMeItemResponse;)Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeItemEntity;", "Lcom/kakaopay/account/sameci/data/response/SameCiAccountAuthRequestResponse;", "LO80/a;", "b", "(Lcom/kakaopay/account/sameci/data/response/SameCiAccountAuthRequestResponse;)LO80/a;", "Lcom/kakaopay/account/sameci/data/response/SameCiSignupLimitResponse;", "LO80/c;", "d", "(Lcom/kakaopay/account/sameci/data/response/SameCiSignupLimitResponse;)LO80/c;", "", "a", "(Ljava/lang/String;)Ljava/lang/String;", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class b {
    public static final String a(String str) {
        String str2 = new SimpleDateFormat("yyyy.MM.dd HH:mm").format(new Date(Long.parseLong(str)));
        Intrinsics.i(str2, "format(...)");
        return str2;
    }

    public static final SameCiAccountAuthRequestEntity b(SameCiAccountAuthRequestResponse sameCiAccountAuthRequestResponse) {
        Intrinsics.j(sameCiAccountAuthRequestResponse, "<this>");
        return new SameCiAccountAuthRequestEntity(sameCiAccountAuthRequestResponse.getAuthTransactionId(), sameCiAccountAuthRequestResponse.getCompleted());
    }

    public static final SameCiAccountCheckEntity c(SameCiAccountCheckResponse sameCiAccountCheckResponse) {
        Intrinsics.j(sameCiAccountCheckResponse, "<this>");
        return new SameCiAccountCheckEntity(sameCiAccountCheckResponse.getCanDeactivate());
    }

    public static final SameCiSignupLimitEntity d(SameCiSignupLimitResponse sameCiSignupLimitResponse) {
        Intrinsics.j(sameCiSignupLimitResponse, "<this>");
        Boolean result = sameCiSignupLimitResponse.getResult();
        boolean zBooleanValue = result != null ? result.booleanValue() : false;
        String message = sameCiSignupLimitResponse.getMessage();
        if (message == null) {
            message = "";
        }
        return new SameCiSignupLimitEntity(zBooleanValue, message);
    }

    public static final SameCiAccountMeEntity e(SameCiAccountMeResponse sameCiAccountMeResponse) {
        Intrinsics.j(sameCiAccountMeResponse, "<this>");
        List<SameCiAccountMeItemResponse> listC = sameCiAccountMeResponse.c();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listC, 10));
        Iterator<T> it = listC.iterator();
        while (it.hasNext()) {
            arrayList.add(f((SameCiAccountMeItemResponse) it.next()));
        }
        return new SameCiAccountMeEntity(arrayList, sameCiAccountMeResponse.getDisplayId());
    }

    public static final SameCiAccountMeItemEntity f(SameCiAccountMeItemResponse sameCiAccountMeItemResponse) {
        Intrinsics.j(sameCiAccountMeItemResponse, "<this>");
        return new SameCiAccountMeItemEntity(sameCiAccountMeItemResponse.getDisplayId(), a(sameCiAccountMeItemResponse.getLastAccessAt()));
    }
}
