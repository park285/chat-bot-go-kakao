package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import Py0.d;
import Qy0.T0;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusOption;
import com.kakao.talk.bubble.plusleverage.model.component.PlusQuiz;
import com.kakao.talk.bubble.plusleverage.model.content.PlusFeedContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusQuizContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0019\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002/.B5\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b&\u0010!\u001a\u0004\b$\u0010%R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010!\u001a\u0004\b)\u0010*R\"\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010(\u0012\u0004\b-\u0010!\u001a\u0004\b,\u0010*¨\u00060"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "quiz", "", "answer", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "correctItem", "incorrectItem", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;ILcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;ILcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "j", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;", "setQuiz", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusQuiz;)V", "getQuiz$annotations", "()V", "c", "I", "g", "()I", "getAnswer$annotations", "d", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "h", "()Lcom/kakao/talk/bubble/plusleverage/model/content/PlusFeedContent;", "getCorrectItem$annotations", "i", "getIncorrectItem$annotations", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusQuizContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusQuiz quiz;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int answer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PlusFeedContent correctItem;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PlusFeedContent incorrectItem;

    /* JADX INFO: compiled from: PlusQuizContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusQuizContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusQuizContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlusQuizContent() {
        this((PlusQuiz) null, 0, (PlusFeedContent) null, (PlusFeedContent) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void k(PlusQuizContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        if (output.o(serialDesc, 0) || self.quiz != null) {
            output.z(serialDesc, 0, PlusQuiz.a.a, self.quiz);
        }
        if (output.o(serialDesc, 1) || self.answer != -1) {
            output.l(serialDesc, 1, self.answer);
        }
        if (output.o(serialDesc, 2) || self.correctItem != null) {
            output.z(serialDesc, 2, PlusFeedContent.a.a, self.correctItem);
        }
        if (!output.o(serialDesc, 3) && self.incorrectItem == null) {
            return;
        }
        output.z(serialDesc, 3, PlusFeedContent.a.a, self.incorrectItem);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        PlusFeedContent plusFeedContent;
        PlusFeedContent plusFeedContent2;
        List<PlusOption> listF;
        PlusQuiz plusQuiz = this.quiz;
        if (plusQuiz != null && plusQuiz.isValid()) {
            PlusQuiz plusQuiz2 = this.quiz;
            int size = (plusQuiz2 == null || (listF = plusQuiz2.f()) == null) ? 0 : listF.size();
            int i = this.answer;
            if (i >= 0 && i < size && (((plusFeedContent = this.correctItem) == null || plusFeedContent.e()) && ((plusFeedContent2 = this.incorrectItem) == null || plusFeedContent2.e()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getAnswer() {
        return this.answer;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final PlusFeedContent getCorrectItem() {
        return this.correctItem;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final PlusFeedContent getIncorrectItem() {
        return this.incorrectItem;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final PlusQuiz getQuiz() {
        return this.quiz;
    }

    public /* synthetic */ PlusQuizContent(int i, PlusQuiz plusQuiz, int i2, PlusFeedContent plusFeedContent, PlusFeedContent plusFeedContent2, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.quiz = null;
        } else {
            this.quiz = plusQuiz;
        }
        if ((i & 2) == 0) {
            this.answer = -1;
        } else {
            this.answer = i2;
        }
        if ((i & 4) == 0) {
            this.correctItem = null;
        } else {
            this.correctItem = plusFeedContent;
        }
        if ((i & 8) == 0) {
            this.incorrectItem = null;
        } else {
            this.incorrectItem = plusFeedContent2;
        }
    }

    public /* synthetic */ PlusQuizContent(PlusQuiz plusQuiz, int i, PlusFeedContent plusFeedContent, PlusFeedContent plusFeedContent2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : plusQuiz, (i2 & 2) != 0 ? -1 : i, (i2 & 4) != 0 ? null : plusFeedContent, (i2 & 8) != 0 ? null : plusFeedContent2);
    }

    public PlusQuizContent(PlusQuiz plusQuiz, int i, PlusFeedContent plusFeedContent, PlusFeedContent plusFeedContent2) {
        this.quiz = plusQuiz;
        this.answer = i;
        this.correctItem = plusFeedContent;
        this.incorrectItem = plusFeedContent2;
    }
}
