package com.kakao.talk.chatbot.model;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import com.kakao.talk.chatbot.model.AiChatBotUtterances;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: renamed from: com.kakao.talk.chatbot.model.AiChatBotRecommendedUtterance$Response, reason: from toString */
/* JADX INFO: compiled from: AiChatBotRecommendedUtterenace.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002\u001e$B\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!¨\u0006%"}, d2 = {"com/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response", "", "", "Lcom/kakao/talk/chatbot/model/AiChatBotUtterances;", "recommendedUtterances", "<init>", "(Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/util/List;LQy0/T0;)V", "Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "getRecommendedUtterances$annotations", "()V", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Response {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int b = 8;

    @JvmField
    public static final KSerializer<Object>[] c = {new f<>(AiChatBotUtterances.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<AiChatBotUtterances> recommendedUtterances;

    /* JADX INFO: renamed from: com.kakao.talk.chatbot.model.AiChatBotRecommendedUtterance$Response$Companion, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AiChatBotRecommendedUtterenace.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatbot/model/AiChatBotRecommendedUtterance$Response;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<Response> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Response() {
        List list = null;
        this(list, 1, (DefaultConstructorMarker) list);
    }

    @JvmStatic
    public static final /* synthetic */ void c(Response self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = c;
        if (!output.o(serialDesc, 0) && Intrinsics.e(self.recommendedUtterances, CollectionsKt.emptyList())) {
            return;
        }
        output.B(serialDesc, 0, pVarArr[0], self.recommendedUtterances);
    }

    public final List<AiChatBotUtterances> b() {
        return this.recommendedUtterances;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Response) && Intrinsics.e(this.recommendedUtterances, ((Response) other).recommendedUtterances);
    }

    public int hashCode() {
        return this.recommendedUtterances.hashCode();
    }

    public String toString() {
        return "Response(recommendedUtterances=" + this.recommendedUtterances + ")";
    }

    public /* synthetic */ Response(int i, List list, T0 t0) {
        if ((i & 1) == 0) {
            this.recommendedUtterances = CollectionsKt.emptyList();
        } else {
            this.recommendedUtterances = list;
        }
    }

    public Response(List<AiChatBotUtterances> list) {
        Intrinsics.j(list, "recommendedUtterances");
        this.recommendedUtterances = list;
    }

    public /* synthetic */ Response(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
