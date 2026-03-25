package com.kakao.talk.chatbot;

import android.text.Spanned;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C2730t;
import zg.p;
import zg.q;

/* JADX INFO: compiled from: AiChatBotCommandAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a1\u0010\u000b\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0012\u001a\u0004\u0018\u00010\u00002\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "e", "(Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment$Shortcut;", "Lhp/t;", "chatRoom", "", "message", "", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "b", "(Lhp/t;Ljava/lang/CharSequence;Ljava/util/List;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "", "chatBotIds", "", "f", "(Ljava/util/List;Ljava/util/List;)Z", "c", "(Ljava/util/List;Ljava/util/List;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "g", "(Ljava/lang/CharSequence;)Z", "d", "(Ljava/lang/CharSequence;)Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class a {
    public static final AiChatBotCommandAttachment b(C2730t c2730t, CharSequence charSequence, List<Mention> list) {
        if (f(c2730t.V(), list)) {
            return c(c2730t.V(), list);
        }
        if (g(charSequence)) {
            return d(charSequence);
        }
        return null;
    }

    public static final AiChatBotCommandAttachment c(List<Long> list, List<Mention> list2) {
        if (list2 != null) {
            List<Mention> list3 = list2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
            Iterator<T> it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(Long.valueOf(((Mention) it.next()).getUserId()));
            }
            Long l = (Long) CollectionsKt.firstOrNull(CollectionsKt.intersect(arrayList, CollectionsKt.toSet(list)));
            if (l != null) {
                return AiChatBotCommandAttachment.Mention.INSTANCE.a(l.longValue(), arrayList.indexOf(l));
            }
        }
        return null;
    }

    public static final AiChatBotCommandAttachment d(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return null;
        }
        Spanned spanned = (Spanned) charSequence;
        q qVarB = b.b(spanned);
        if (qVarB != null) {
            return AiChatBotCommandAttachment.Shortcut.INSTANCE.a(qVarB.d(), qVarB.c());
        }
        p pVarA = b.a(spanned);
        if (pVarA == null) {
            return null;
        }
        return AiChatBotCommandAttachment.Shortcut.INSTANCE.a(pVarA.a().getPlusId(), pVarA.a().getLen());
    }

    public static final AiChatBotCommandAttachment.Shortcut e(AiChatBotCommandAttachment aiChatBotCommandAttachment) {
        if (aiChatBotCommandAttachment instanceof AiChatBotCommandAttachment.Shortcut) {
            return (AiChatBotCommandAttachment.Shortcut) aiChatBotCommandAttachment;
        }
        return null;
    }

    public static final boolean f(List<Long> list, List<Mention> list2) {
        if (list2 == null) {
            return false;
        }
        List<Mention> list3 = list2;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
        Iterator<T> it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Mention) it.next()).getUserId()));
        }
        return !CollectionsKt.intersect(arrayList, CollectionsKt.toSet(list)).isEmpty();
    }

    public static final boolean g(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return false;
        }
        Spanned spanned = (Spanned) charSequence;
        return (b.b(spanned) == null && b.a(spanned) == null) ? false : true;
    }
}
