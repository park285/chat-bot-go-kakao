package ry0;

import Kp.b;
import com.kakao.talk.core.loco.f;
import eq.Response;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ry0.C0814d;

/* JADX INFO: renamed from: Xp.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoContract.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001Jl\u0010\f\u001a\u00020\u00062B\u0010\b\u001a>\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012*\u0012(\u0012$\u0012\"\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002j\u0002`\u00070\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\tH¦@¢\u0006\u0004\b\f\u0010\rJI\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014H'¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0011H'¢\u0006\u0004\b\u001c\u0010\u001dJ\u0083\u0001\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00162\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0011H'¢\u0006\u0004\b)\u0010*J1\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010\u00162\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0011H'¢\u0006\u0004\b.\u0010\u001dJ#\u00100\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010\u00162\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0011H'¢\u0006\u0004\b0\u00101¨\u00062"}, d2 = {"LXp/s;", "", "Lkotlin/Function2;", "Leq/V0;", "Lkotlin/coroutines/Continuation;", "Leq/O0;", "", "Lcom/kakao/talk/core/loco/OnFetchChatList;", "onConnected", "Lkotlin/Function1;", "LXp/t;", "onFail", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "memberIds", "", "nickName", "profileImageUrlPart", "", "memoChat", "Lcom/kakao/talk/core/loco/f;", "Leq/K;", "d", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/kakao/talk/core/loco/f;", "clientId", "Leq/t1;", "f", "(Ljava/util/List;Ljava/lang/String;)Lcom/kakao/talk/core/loco/f;", "linkId", "encodedLinkId", "linkUrl", "referer", "", "channelNumber", "memberId", "verbose", "adid", "params", "Leq/C0;", "b", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/kakao/talk/core/loco/f;", "chatIds", "chatTypes", "Leq/l0;", "c", "Leq/f0;", "a", "(Ljava/lang/String;)Lcom/kakao/talk/core/loco/f;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1313s {

    /* JADX INFO: renamed from: Xp.s$a */
    /* JADX INFO: compiled from: LocoContract.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        public static /* synthetic */ f a(InterfaceC1313s interfaceC1313s, List list, String str, String str2, Boolean bool, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createChatRoom-WzGthDg");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                bool = Boolean.FALSE;
            }
            return interfaceC1313s.d(list, str, str2, bool);
        }

        public static /* synthetic */ f b(InterfaceC1313s interfaceC1313s, List list, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createPChatRoom-_J_-ubo");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            return interfaceC1313s.f(list, str);
        }

        public static /* synthetic */ f c(InterfaceC1313s interfaceC1313s, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMCMeta-yU-vbW4");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            return interfaceC1313s.a(str);
        }

        public static /* synthetic */ f d(InterfaceC1313s interfaceC1313s, List list, String str, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMetas-_J_-ubo");
            }
            if ((i & 2) != 0) {
                str = null;
            }
            return interfaceC1313s.c(list, str);
        }

        public static /* synthetic */ f e(InterfaceC1313s interfaceC1313s, Long l, String str, String str2, String str3, Integer num, Long l2, String str4, String str5, String str6, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinInfo-TrvyTKI");
            }
            if ((i & 1) != 0) {
                l = null;
            }
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                str3 = null;
            }
            if ((i & 16) != 0) {
                num = null;
            }
            if ((i & 32) != 0) {
                l2 = null;
            }
            if ((i & 64) != 0) {
                str4 = null;
            }
            if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0) {
                str5 = C0814d.a(b.a).getId();
            }
            if ((i & 256) != 0) {
                str6 = null;
            }
            return interfaceC1313s.b(l, str, str2, str3, num, l2, str4, str5, str6);
        }
    }

    f<Response> a(String chatTypes);

    f<eq.Response> b(Long linkId, String encodedLinkId, String linkUrl, String referer, Integer channelNumber, Long memberId, String verbose, String adid, String params);

    f<eq.Response> c(List<Long> chatIds, String chatTypes);

    f<eq.Response> d(List<Long> memberIds, String nickName, String profileImageUrlPart, Boolean memoChat);

    Object e(Function2<? super eq.Response, ? super Continuation<? super Function2<? super eq.Response, ? super Continuation<? super Unit>, ? extends Object>>, ? extends Object> function2, Function1<? super InterfaceC1314t, Unit> function1, Continuation<? super Unit> continuation);

    f<eq.Response> f(List<Long> memberIds, String clientId);
}
