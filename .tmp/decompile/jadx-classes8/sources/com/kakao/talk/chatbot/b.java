package com.kakao.talk.chatbot;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import zg.p;
import zg.q;

/* JADX INFO: compiled from: AiChatBotShortcutCommandSpanUtil.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\u000e\u001a\u00020\r*\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroid/text/Spanned;", "", "c", "(Landroid/text/Spanned;)Z", "Lzg/q;", "b", "(Landroid/text/Spanned;)Lzg/q;", "Lzg/p;", "a", "(Landroid/text/Spanned;)Lzg/p;", "Landroid/text/SpannableStringBuilder;", "Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;", "attachment", "", "d", "(Landroid/text/SpannableStringBuilder;Lcom/kakao/talk/chatbot/AiChatBotCommandAttachment;)V", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class b {
    public static final p a(Spanned spanned) {
        p[] pVarArr;
        if (spanned == null || (pVarArr = (p[]) spanned.getSpans(0, 11, p.class)) == null) {
            return null;
        }
        return (p) ArraysKt___ArraysKt.z0(pVarArr);
    }

    public static final q b(Spanned spanned) {
        q[] qVarArr;
        if (spanned == null || (qVarArr = (q[]) spanned.getSpans(0, 11, q.class)) == null) {
            return null;
        }
        return (q) ArraysKt___ArraysKt.z0(qVarArr);
    }

    public static final boolean c(Spanned spanned) {
        Intrinsics.j(spanned, "<this>");
        return b(spanned) != null;
    }

    public static final void d(SpannableStringBuilder spannableStringBuilder, AiChatBotCommandAttachment aiChatBotCommandAttachment) {
        Intrinsics.j(spannableStringBuilder, "<this>");
        if (aiChatBotCommandAttachment == null || !(aiChatBotCommandAttachment instanceof AiChatBotCommandAttachment.Shortcut)) {
            return;
        }
        AiChatBotCommandAttachment.Shortcut shortcut = (AiChatBotCommandAttachment.Shortcut) aiChatBotCommandAttachment;
        Pair pairA = TuplesKt.a(0, Integer.valueOf(shortcut.getLen() + 1));
        spannableStringBuilder.setSpan(new p(shortcut), ((Number) pairA.c()).intValue(), ((Number) pairA.d()).intValue(), 33);
    }
}
