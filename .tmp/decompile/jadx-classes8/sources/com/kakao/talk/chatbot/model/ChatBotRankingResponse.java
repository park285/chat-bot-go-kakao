package com.kakao.talk.chatbot.model;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import com.kakao.talk.chatbot.model.Content;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: ChatBotRankingResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u0014\u001aB\u0017\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/kakao/talk/chatbot/model/ChatBotRankingResponse;", "", "", "Lcom/kakao/talk/chatbot/model/Content;", "content", "<init>", "(Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/chatbot/model/ChatBotRankingResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "getContent$annotations", "()V", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatBotRankingResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int b = 8;

    @JvmField
    public static final KSerializer<Object>[] c = {new f<>(Content.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<Content> content;

    /* JADX INFO: compiled from: ChatBotRankingResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chatbot/model/ChatBotRankingResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatbot/model/ChatBotRankingResponse;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatBotRankingResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ChatBotRankingResponse() {
        List list = null;
        this(list, 1, (DefaultConstructorMarker) list);
    }

    @JvmStatic
    public static final /* synthetic */ void c(ChatBotRankingResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = c;
        if (!output.o(serialDesc, 0) && Intrinsics.e(self.content, CollectionsKt.emptyList())) {
            return;
        }
        output.B(serialDesc, 0, pVarArr[0], self.content);
    }

    public final List<Content> b() {
        return this.content;
    }

    public /* synthetic */ ChatBotRankingResponse(int i, List list, T0 t0) {
        if ((i & 1) == 0) {
            this.content = CollectionsKt.emptyList();
        } else {
            this.content = list;
        }
    }

    public ChatBotRankingResponse(List<Content> list) {
        Intrinsics.j(list, "content");
        this.content = list;
    }

    public /* synthetic */ ChatBotRankingResponse(List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list);
    }
}
