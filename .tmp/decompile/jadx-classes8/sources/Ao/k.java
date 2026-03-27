package Ao;

import EU.x;
import Eo.p;
import Io.SpoilerAttachment;
import KO.o;
import L00.H2;
import L00.x0;
import Ry0.w;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.view.View;
import com.kakao.talk.chat.ChatMessage;
import com.kakao.talk.chat.emoji.EmojiAttachment;
import com.kakao.talk.chat.emoji.EmojiInfo;
import com.kakao.talk.chat.mention.AllMention;
import com.kakao.talk.chat.mention.Mention;
import com.kakao.talk.chat.mention.MentionNonCrashException;
import com.kakao.talk.chat.spoiler.Spoiler;
import com.kakao.talk.chatbot.AiChatBotCommandAttachment;
import com.kakao.talk.core.exception.NonCrashLogException;
import com.kakao.talk.db.model.Friend;
import com.kakao.talk.log.noncrash.EmoticonNonCrashException;
import com.kakao.talk.module.openlink.contract.OpenLinkModuleFacade;
import com.kakao.talk.moim.model.PostContent;
import com.kakao.talk.net.retrofit.service.newscrap.model.ScrapMessagePreviewResponse;
import com.kakao.talk.openlink.db.model.OpenLink;
import com.kakao.talk.openlink.model.openposting.OpenProfileFriendData;
import com.kakao.talk.profile.ui.home.viewer.ProfileActivity;
import com.kakao.talk.profile.ui.model.ProfileReferer;
import com.kakao.talk.widget.chip.type.AllMentionSpanToken;
import com.kakao.talk.widget.chip.type.AnimatedEmojiSpan;
import com.kakao.talk.widget.chip.type.TalkSpanToken;
import com.kakao.talk.widget.chip.type.UserAllChip;
import com.kakao.talk.widget.chip.type.UserChip;
import hN.q;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import jp.EnumC2843a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import mf.O3;
import ry0.C1560c;
import ry0.C2730t;
import ry0.InterfaceC1569i;
import yM.t;

/* JADX INFO: compiled from: ChatMessages.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001aM\u0010\f\u001a\u00020\u0000*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f2\u0006\u0010\u000e\u001a\u00020\u00002\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\u0006\u0010\u000e\u001a\u00020\u00002\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0014\u001a/\u0010\u001c\u001a\u00020\u001b*\u00020\u00002\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000f2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000f¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000f*\u00020\u0003¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010\"\u001a\u0004\u0018\u00010!*\u00020\u0003¢\u0006\u0004\b\"\u0010#\u001a\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b%\u0010&\u001a\u0019\u0010(\u001a\u0004\u0018\u00010'2\b\u0010$\u001a\u0004\u0018\u00010!¢\u0006\u0004\b(\u0010)\u001a\u001b\u0010+\u001a\b\u0012\u0004\u0012\u00020*0\u000f2\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b+\u0010&\u001a\u0015\u0010-\u001a\u00020,2\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b-\u0010.\u001a\u0013\u0010/\u001a\u0004\u0018\u00010'*\u00020'¢\u0006\u0004\b/\u00100\u001a\u0011\u00101\u001a\u00020!*\u00020\u0003¢\u0006\u0004\b1\u0010#\u001a\u0011\u00102\u001a\u00020\u0003*\u00020!¢\u0006\u0004\b2\u00103\u001a#\u00105\u001a\u00020!2\u0006\u00104\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b5\u00106\u001a=\u00109\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015080\u000f2\u0006\u00107\u001a\u00020\u00012\u0006\u00104\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b9\u0010:\"\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006?"}, d2 = {"", "Lhp/t;", "chat", "Lcom/kakao/talk/chat/ChatMessage;", "p", "(Ljava/lang/CharSequence;Lhp/t;)Lcom/kakao/talk/chat/ChatMessage;", "", "clickable", "isOpenChat", "myMentionHighlight", "isMosaic", "needMaskSpoiler", "z", "(Lcom/kakao/talk/chat/ChatMessage;ZZLhp/t;ZZZ)Ljava/lang/CharSequence;", "maskedMessage", "", "Lcom/kakao/talk/chat/mention/Mention;", "mentions", "LAo/a;", "l", "(Ljava/lang/CharSequence;Ljava/util/List;)Ljava/util/List;", "", "m", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "emojiInfo", "Lcom/kakao/talk/widget/chip/type/AnimatedEmojiSpan;", "emojiSpans", "Landroid/text/SpannableString;", "g", "(Ljava/lang/CharSequence;Ljava/util/List;Ljava/util/List;)Landroid/text/SpannableString;", "Lcom/kakao/talk/moim/model/PostContent$Element;", "x", "(Lcom/kakao/talk/chat/ChatMessage;)Ljava/util/List;", "", "i", "(Lcom/kakao/talk/chat/ChatMessage;)Ljava/lang/String;", "jsonString", "t", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "r", "(Ljava/lang/String;)Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "B", "Lcom/kakao/talk/net/retrofit/service/newscrap/model/ScrapMessagePreviewResponse;", "C", "(Ljava/lang/String;)Lcom/kakao/talk/net/retrofit/service/newscrap/model/ScrapMessagePreviewResponse;", "h", "(Lcom/kakao/talk/chat/emoji/EmojiAttachment;)Lcom/kakao/talk/chat/emoji/EmojiAttachment;", "s", "q", "(Ljava/lang/String;)Lcom/kakao/talk/chat/ChatMessage;", "message", "u", "(Ljava/lang/CharSequence;Ljava/util/List;)Ljava/lang/String;", "chatRoom", "Lkotlin/Pair;", "n", "(Lhp/t;Ljava/lang/CharSequence;Ljava/util/List;)Ljava/util/List;", "LRy0/b;", "a", "LRy0/b;", "json", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName
@SourceDebugExtension
public final class k {
    public static final Ry0.b a = w.b((Ry0.b) null, new Function1() { // from class: Ao.g
        public final Object invoke(Object obj) {
            return k.o((Ry0.e) obj);
        }
    }, 1, (Object) null);

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e((Integer) ((Pair) t).g(), (Integer) ((Pair) t2).g());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            MentionAt mention = ((ChatMessageChunk) t2).getMention();
            Integer numValueOf = mention != null ? Integer.valueOf(mention.getIndex()) : null;
            MentionAt mention2 = ((ChatMessageChunk) t).getMention();
            return px0.c.e(numValueOf, mention2 != null ? Integer.valueOf(mention2.getIndex()) : null);
        }
    }

    /* JADX INFO: compiled from: ChatMessages.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Ao/k$c", "Lcom/kakao/talk/widget/chip/type/UserChip;", "", "getUserId", "()J", "userId", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements UserChip {
        public final /* synthetic */ MentionAt C;

        public c(MentionAt mentionAt) {
            this.C = mentionAt;
        }

        public long getUserId() {
            return this.C.getUserId();
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d<T> implements Comparator {
        public final /* synthetic */ CharSequence C;

        public d(CharSequence charSequence) {
            this.C = charSequence;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return px0.c.e(Integer.valueOf(((Spanned) this.C).getSpanStart((TalkSpanToken) t)), Integer.valueOf(((Spanned) this.C).getSpanStart((TalkSpanToken) t2)));
        }
    }

    /* JADX INFO: compiled from: ChatMessages.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ao/k$e", "Landroid/text/style/CharacterStyle;", "Landroid/text/TextPaint;", "ds", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e extends CharacterStyle {
        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.j(ds2, "ds");
            ds2.setMaskFilter(null);
            ds2.bgColor = 0;
            ds2.setColor(c50.b.b(ds2.getColor(), 100));
            ds2.setShader(null);
        }
    }

    /* JADX INFO: compiled from: ChatMessages.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Ao/k$f", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "", "onClick", "(Landroid/view/View;)V", "Landroid/text/TextPaint;", "ds", "updateDrawState", "(Landroid/text/TextPaint;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f extends ClickableSpan {
        public final /* synthetic */ C2730t C;
        public final /* synthetic */ boolean D;
        public final /* synthetic */ Friend E;

        public f(C2730t c2730t, boolean z, Friend friend) {
            this.C = c2730t;
            this.D = z;
            this.E = friend;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intent intentB;
            Intrinsics.j(widget, "widget");
            Context context = widget.getContext();
            HashMap mapP = Bi.i.a.p("C002", this.C, "m");
            if (this.D) {
                C2730t c2730t = this.C;
                if (c2730t == null) {
                    return;
                }
                if (this.E.M()) {
                    OpenLinkModuleFacade openLinkModuleFacadeM = t.M();
                    Intrinsics.g(context);
                    intentB = OpenLinkModuleFacade.b.c(openLinkModuleFacadeM, context, (OpenLink) null, new OpenProfileFriendData(c2730t.getId(), this.E), (String) null, (HR.a) null, 24, (Object) null);
                } else {
                    OpenLink openLinkC = q.y().c(c2730t.getLinkId());
                    if (openLinkC == null) {
                        return;
                    }
                    if (openLinkC.V() && openLinkC.h() && q.y().t(openLinkC, this.E.getId())) {
                        OpenLinkModuleFacade openLinkModuleFacadeM2 = t.M();
                        Intrinsics.g(context);
                        intentB = OpenLinkModuleFacade.b.c(openLinkModuleFacadeM2, context, openLinkC, new OpenProfileFriendData(c2730t.getId(), this.E), (String) null, (HR.a) null, 24, (Object) null);
                    } else {
                        OpenLinkModuleFacade openLinkModuleFacadeM3 = t.M();
                        Intrinsics.g(context);
                        boolean z = true;
                        Friend friend = this.E;
                        if (c2730t.y1() != EnumC2843a.OpenMulti) {
                            z = false;
                        }
                        intentB = openLinkModuleFacadeM3.openLinkChatMemberIntent(context, friend, z, c2730t.getId(), openLinkC, mapP);
                    }
                }
            } else if (this.E.T0()) {
                C2730t c2730t2 = this.C;
                String str = (c2730t2 == null || !O3.C(c2730t2)) ? "home_normal_chatroom_mo" : "home_ch_chatroom_mo";
                Intrinsics.g(context);
                intentB = x.d(context, this.E);
                if (intentB != null) {
                    intentB.putExtra("block_log_referer", str);
                } else {
                    intentB = null;
                }
            } else {
                ProfileActivity.a aVar = ProfileActivity.R;
                Intrinsics.g(context);
                long jP = this.E.getId();
                C2730t c2730t3 = this.C;
                Intent intentE = ProfileActivity.a.e(aVar, context, jP, new ProfileReferer(mapP, new ProfileReferer.Referrer.ChatRoom(c2730t3 != null ? Long.valueOf(c2730t3.getId()) : null)), (String) null, (String) null, 24, (Object) null);
                context = context;
                intentB = x0.b(intentE, Integer.valueOf(widget.hashCode()), 0L, 2, (Object) null);
            }
            if (intentB != null) {
                context.startActivity(intentB);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            Intrinsics.j(ds2, "ds");
            ds2.setColor(ds2.linkColor);
        }
    }

    /* JADX INFO: compiled from: ChatMessages.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Ao/k$g", "Lcom/kakao/talk/widget/chip/type/UserChip;", "", "getUserId", "()J", "userId", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements UserChip {
        public final /* synthetic */ MentionAt C;

        public g(MentionAt mentionAt) {
            this.C = mentionAt;
        }

        public long getUserId() {
            return this.C.getUserId();
        }
    }

    public static /* synthetic */ CharSequence A(ChatMessage chatMessage, boolean z, boolean z2, C2730t c2730t, boolean z3, boolean z4, boolean z5, int i, Object obj) {
        if ((i & 4) != 0) {
            c2730t = null;
        }
        return z(chatMessage, z, z2, c2730t, (i & 8) != 0 ? false : z3, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? false : z5);
    }

    public static final List<Spoiler> B(String str) {
        Object objB;
        Intrinsics.j(str, "jsonString");
        try {
            Result.Companion companion = Result.D;
            Ry0.b bVar = a;
            bVar.a();
            objB = Result.b((List) bVar.c(new Qy0.f(Spoiler.INSTANCE.serializer()), str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            InterfaceC1569i.a.a(C1560c.a, new NonCrashLogException("Spoilers parse error: " + str, thE), null, 2, null);
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.g(objB)) {
            objB = listEmptyList;
        }
        return (List) objB;
    }

    public static final ScrapMessagePreviewResponse C(String str) {
        Intrinsics.j(str, "jsonString");
        Ry0.b bVar = a;
        bVar.a();
        return (ScrapMessagePreviewResponse) bVar.c(ScrapMessagePreviewResponse.Companion.serializer(), str);
    }

    public static final SpannableString g(CharSequence charSequence, List<EmojiInfo> list, List<? extends AnimatedEmojiSpan> list2) {
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(list, "emojiInfo");
        SpannableString spannableString = new SpannableString(charSequence);
        List<? extends AnimatedEmojiSpan> list3 = list2;
        if (list3 != null && !list3.isEmpty() && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (EmojiInfo emojiInfo : list) {
                Iterator<T> it = emojiInfo.b().iterator();
                while (it.hasNext()) {
                    arrayList.add(new Pair(Integer.valueOf(((Number) it.next()).intValue()), Integer.valueOf(emojiInfo.getLen())));
                }
            }
            if (arrayList.size() > 1) {
                kotlin.collections.k.sortWith(arrayList, new a());
            }
            if (arrayList.size() == list2.size()) {
                String string = charSequence.toString();
                int i = 0;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (i < string.length()) {
                    int i5 = i2 + 1;
                    if (string.charAt(i) == '(' && (i3 = i3 + 1) == ((Number) ((Pair) arrayList.get(i4)).g()).intValue() && ((Number) ((Pair) arrayList.get(i4)).h()).intValue() + i2 <= string.length()) {
                        spannableString.setSpan(list2.get(i4), i2, ((Number) ((Pair) arrayList.get(i4)).h()).intValue() + i2, 33);
                        i4++;
                        if (i4 >= list2.size()) {
                            break;
                        }
                    }
                    i++;
                    i2 = i5;
                }
            }
        }
        return spannableString;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.kakao.talk.chat.emoji.EmojiAttachment h(com.kakao.talk.chat.emoji.EmojiAttachment r4) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ao.k.h(com.kakao.talk.chat.emoji.EmojiAttachment):com.kakao.talk.chat.emoji.EmojiAttachment");
    }

    public static final String i(ChatMessage chatMessage) {
        Object next;
        Intrinsics.j(chatMessage, "<this>");
        Iterator it = SequencesKt___SequencesKt.e0(SequencesKt___SequencesKt.R(new Ao.c(chatMessage.getMessage(), chatMessage.e(), 0, 4, null), new Function1() { // from class: Ao.e
            public final Object invoke(Object obj) {
                return Boolean.valueOf(k.j((ChatMessageChunk) obj));
            }
        }), new Function1() { // from class: Ao.f
            public final Object invoke(Object obj) {
                return k.k((ChatMessageChunk) obj);
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((String) next) != null) {
                break;
            }
        }
        return (String) next;
    }

    public static final boolean j(ChatMessageChunk chatMessageChunk) {
        Intrinsics.j(chatMessageChunk, "it");
        return chatMessageChunk.getMention() == null;
    }

    public static final String k(ChatMessageChunk chatMessageChunk) {
        Intrinsics.j(chatMessageChunk, "it");
        return N20.d.a.c(chatMessageChunk.getMessage().toString());
    }

    public static final List<ChatMessageChunk> l(CharSequence charSequence, List<Mention> list) {
        ArrayList arrayList = new ArrayList();
        for (ChatMessageChunk chatMessageChunk : new Ao.c(charSequence, list, 0, 4, null)) {
            if (chatMessageChunk.getMention() != null) {
                arrayList.add(chatMessageChunk);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new b());
    }

    public static final List<Integer> m(CharSequence charSequence, List<Mention> list) {
        int i;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = new Ao.c(charSequence, list, 0, 4, null).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ChatMessageChunk chatMessageChunk = (ChatMessageChunk) it.next();
            MentionAt mention = chatMessageChunk.getMention();
            if (mention != null) {
                SpannableString spannableString = new SpannableString(chatMessageChunk.getMessage());
                spannableString.setSpan(new c(mention), 0, spannableString.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
            } else {
                spannableStringBuilder.append(chatMessageChunk.getMessage());
            }
        }
        SpannedString spannedString = new SpannedString(spannableStringBuilder);
        Object[] spans = spannedString.getSpans(0, spannedString.length(), UserChip.class);
        ArrayList arrayList = new ArrayList(spans.length);
        for (Object obj : spans) {
            arrayList.add(Integer.valueOf(spannedString.getSpanStart((UserChip) obj)));
        }
        return CollectionsKt.sortedDescending(arrayList);
    }

    public static final List<Pair<Integer, Integer>> n(C2730t c2730t, CharSequence charSequence, List<Mention> list) {
        Intrinsics.j(c2730t, "chatRoom");
        Intrinsics.j(charSequence, "message");
        Intrinsics.j(list, "mentions");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (ChatMessageChunk chatMessageChunk : new Ao.c(charSequence, list, 0, 4, null)) {
            int length = chatMessageChunk.getMention() == null ? chatMessageChunk.getMessage().length() : o.l.a(c2730t, O3.q(c2730t) ? fO.e.a.d(chatMessageChunk.getMention().getUserId(), c2730t.getLinkId()) : fO.e.a.b(c2730t.getId(), chatMessageChunk.getMention().getUserId())).l().length();
            if (chatMessageChunk.getMention() != null) {
                arrayList.add(new Pair(Integer.valueOf(i), Integer.valueOf(i + length)));
            }
            i += length;
        }
        return arrayList;
    }

    public static final Unit o(Ry0.e eVar) {
        Intrinsics.j(eVar, "$this$Json");
        eVar.j(true);
        eVar.k(true);
        eVar.g(true);
        eVar.h(true);
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final ChatMessage p(CharSequence charSequence, C2730t c2730t) throws NoWhenBranchMatchedException {
        AllMention allMention;
        int i;
        int i2;
        Object next;
        List<Integer> listB;
        UserChip userChip;
        Friend friendB;
        o oVar;
        Intrinsics.j(charSequence, "<this>");
        Intrinsics.j(c2730t, "chat");
        if (!(charSequence instanceof Spanned)) {
            return new ChatMessage(charSequence, (List) null, (List) null, (AiChatBotCommandAttachment.Shortcut) null, (AllMention) null, (List) null, 62, (DefaultConstructorMarker) null);
        }
        C2730t c2730t2 = c2730t;
        AiChatBotCommandAttachment.Shortcut shortcutE = com.kakao.talk.chatbot.a.e(AiChatBotCommandAttachment.Companion.c(AiChatBotCommandAttachment.INSTANCE, c2730t2, charSequence, null, 4, null));
        Spanned spanned = (Spanned) charSequence;
        SpoilerAttachment spoilerAttachmentA = SpoilerAttachment.INSTANCE.a(spanned);
        UserChip[] userChipArr = (TalkSpanToken[]) spanned.getSpans(0, charSequence.length(), TalkSpanToken.class);
        Intrinsics.g(userChipArr);
        if (userChipArr.length == 0 && shortcutE == null) {
            return new ChatMessage(charSequence, (List) null, (List) null, (AiChatBotCommandAttachment.Shortcut) null, (AllMention) null, spoilerAttachmentA.b(), 30, (DefaultConstructorMarker) null);
        }
        int i3 = 1;
        if (userChipArr.length > 1) {
            ArraysKt___ArraysJvmKt.Y(userChipArr, new d(charSequence));
        }
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        LinkedHashSet<Pair> linkedHashSet = new LinkedHashSet();
        int length = userChipArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        AllMention allMention2 = null;
        while (i4 < length) {
            UserChip userChip2 = userChipArr[i4];
            UserChip[] userChipArr2 = userChipArr;
            int spanStart = spanned.getSpanStart(userChip2);
            AiChatBotCommandAttachment.Shortcut shortcut = shortcutE;
            int spanEnd = spanned.getSpanEnd(userChip2);
            Spanned spanned2 = spanned;
            if (i5 < spanStart) {
                String string = charSequence.subSequence(i5, spanStart).toString();
                allMention = allMention2;
                int i7 = i3;
                int i8 = 0;
                int i9 = 0;
                while (i8 < string.length()) {
                    int i10 = i8;
                    if (string.charAt(i8) == '@') {
                        i9++;
                    }
                    i8 = i10 + 1;
                }
                i6 += i9;
                int i11 = 0;
                int i12 = 0;
                while (i11 < string.length()) {
                    int i13 = i11;
                    if (string.charAt(i11) == '(') {
                        i12++;
                    }
                    i11 = i13 + 1;
                }
                i3 = i7 + i12;
                sb.append(string);
            } else {
                allMention = allMention2;
            }
            if (userChip2 instanceof UserChip) {
                UserChip userChip3 = userChip2;
                Mention mention = (Mention) linkedHashMap.get(Long.valueOf(userChip3.getUserId()));
                if (O3.q(c2730t2)) {
                    i = length;
                    i2 = i4;
                    userChip = userChip3;
                    friendB = fO.e.a.d(userChip3.getUserId(), c2730t2.getLinkId());
                } else {
                    i = length;
                    userChip = userChip3;
                    i2 = i4;
                    friendB = fO.e.a.b(c2730t2.getId(), userChip.getUserId());
                }
                o oVarA = o.l.a(c2730t2, friendB);
                String strJ = oVarA.j();
                sb.append("@" + strJ);
                int i14 = i6 + 1;
                if (mention != null) {
                    mention.b().add(Integer.valueOf(i14));
                    oVar = oVarA;
                } else {
                    oVar = oVarA;
                    linkedHashMap.put(Long.valueOf(userChip.getUserId()), new Mention(userChip.getUserId(), CollectionsKt.mutableListOf(new Integer[]{Integer.valueOf(i14)}), strJ.length()));
                }
                int i15 = 0;
                for (int i16 = 0; i16 < strJ.length(); i16++) {
                    if (strJ.charAt(i16) == '@') {
                        i15++;
                    }
                }
                i6 = i14 + i15;
                int i17 = 0;
                for (int i18 = 0; i18 < strJ.length(); i18++) {
                    if (strJ.charAt(i18) == '(') {
                        i17++;
                    }
                }
                i3 += i17;
                spoilerAttachmentA.c(strJ, oVar.l());
            } else {
                i = length;
                i2 = i4;
                if (userChip2 instanceof AnimatedEmojiSpan) {
                    if (!linkedHashSet.isEmpty()) {
                        for (Pair pair : linkedHashSet) {
                            int iIntValue = ((Number) pair.g()).intValue();
                            if ((spanStart >= ((Number) pair.h()).intValue() || iIntValue > spanStart) && (((Number) pair.g()).intValue() >= spanEnd || spanEnd > ((Number) pair.h()).intValue())) {
                            }
                        }
                    }
                    linkedHashSet.add(new Pair(Integer.valueOf(spanStart), Integer.valueOf(spanEnd)));
                    int i19 = spanEnd - spanStart;
                    String resourceId = ((AnimatedEmojiSpan) userChip2).getResourceId();
                    if (resourceId == null) {
                        resourceId = "";
                    }
                    sb.append(charSequence.subSequence(spanStart, spanEnd).toString());
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        EmojiInfo emojiInfo = (EmojiInfo) next;
                        if (Intrinsics.e(emojiInfo.getId(), resourceId) && emojiInfo.getLen() == i19) {
                            break;
                        }
                    }
                    EmojiInfo emojiInfo2 = (EmojiInfo) next;
                    if (emojiInfo2 == null || (listB = emojiInfo2.b()) == null) {
                        arrayList.add(new EmojiInfo(resourceId, i19, CollectionsKt.mutableListOf(new Integer[]{Integer.valueOf(i3)})));
                    } else {
                        listB.add(Integer.valueOf(i3));
                    }
                    i3++;
                } else if (userChip2 instanceof AllMentionSpanToken) {
                    int i20 = i6 + 1;
                    AllMention allMention3 = new AllMention(i20);
                    sb.append("@all");
                    allMention = allMention3;
                    i6 = i20;
                } else if (!(userChip2 instanceof UserAllChip)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            i5 = spanEnd;
            i4 = i2 + 1;
            c2730t2 = c2730t;
            length = i;
            userChipArr = userChipArr2;
            shortcutE = shortcut;
            spanned = spanned2;
            allMention2 = allMention;
        }
        AiChatBotCommandAttachment.Shortcut shortcut2 = shortcutE;
        AllMention allMention4 = allMention2;
        if (i5 < charSequence.length()) {
            sb.append(charSequence.subSequence(i5, charSequence.length()).toString());
        }
        String string2 = sb.toString();
        Intrinsics.i(string2, "toString(...)");
        return new ChatMessage(string2, CollectionsKt.toList(linkedHashMap.values()), arrayList, shortcut2, allMention4, spoilerAttachmentA.b());
    }

    public static final ChatMessage q(String str) {
        Intrinsics.j(str, "<this>");
        try {
            Ry0.b bVar = a;
            bVar.a();
            return (ChatMessage) bVar.c(ChatMessage.INSTANCE.serializer(), str);
        } catch (Exception unused) {
            return new ChatMessage(str, (List) null, (List) null, (AiChatBotCommandAttachment.Shortcut) null, (AllMention) null, (List) null, 62, (DefaultConstructorMarker) null);
        }
    }

    public static final EmojiAttachment r(String str) {
        Object objB;
        try {
            Result.Companion companion = Result.D;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        if (str != null && !StringsKt__StringsKt.z0(str) && !Intrinsics.e(str, "[]")) {
            Ry0.b bVar = a;
            bVar.a();
            objB = Result.b((EmojiAttachment) bVar.c(EmojiAttachment.INSTANCE.serializer(), str));
            if (Result.e(objB) != null) {
                InterfaceC1569i.a.a(C1560c.a.j(), new EmoticonNonCrashException("emojis parse error: " + str), null, 2, null);
            }
            if (Result.g(objB)) {
                objB = null;
            }
            EmojiAttachment emojiAttachment = (EmojiAttachment) objB;
            if (emojiAttachment != null) {
                return h(emojiAttachment);
            }
            return null;
        }
        return null;
    }

    public static final String s(ChatMessage chatMessage) {
        Intrinsics.j(chatMessage, "<this>");
        Ry0.b bVar = a;
        bVar.a();
        return bVar.b(ChatMessage.INSTANCE.serializer(), chatMessage);
    }

    public static final List<Mention> t(String str) {
        Object objB;
        Intrinsics.j(str, "jsonString");
        if (StringsKt__StringsKt.z0(str)) {
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.D;
            Ry0.b bVar = a;
            bVar.a();
            objB = Result.b((List) bVar.c(new Qy0.f(Mention.INSTANCE.serializer()), str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        Throwable thE = Result.e(objB);
        if (thE != null) {
            InterfaceC1569i.a.a(C1560c.a, new NonCrashLogException("mentions parse error: " + str, thE), null, 2, null);
        }
        List listEmptyList = CollectionsKt.emptyList();
        if (Result.g(objB)) {
            objB = listEmptyList;
        }
        return (List) objB;
    }

    public static final String u(CharSequence charSequence, List<Mention> list) {
        Intrinsics.j(charSequence, "message");
        Intrinsics.j(list, "mentions");
        return SequencesKt___SequencesKt.b0(SequencesKt___SequencesKt.e0(SequencesKt___SequencesKt.R(new Ao.c(charSequence, list, 0, 4, null), new Function1() { // from class: Ao.i
            public final Object invoke(Object obj) {
                return Boolean.valueOf(k.v((ChatMessageChunk) obj));
            }
        }), new Function1() { // from class: Ao.j
            public final Object invoke(Object obj) {
                return k.w((ChatMessageChunk) obj);
            }
        }), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    public static final boolean v(ChatMessageChunk chatMessageChunk) {
        Intrinsics.j(chatMessageChunk, "it");
        return chatMessageChunk.getMention() == null;
    }

    public static final CharSequence w(ChatMessageChunk chatMessageChunk) {
        Intrinsics.j(chatMessageChunk, "it");
        return chatMessageChunk.getMessage();
    }

    public static final List<PostContent.Element> x(ChatMessage chatMessage) {
        Intrinsics.j(chatMessage, "<this>");
        return SequencesKt___SequencesKt.s0(SequencesKt___SequencesKt.e0(new Ao.c(chatMessage.getMessage(), chatMessage.e(), 0, 4, null), new Function1() { // from class: Ao.h
            public final Object invoke(Object obj) {
                return k.y((ChatMessageChunk) obj);
            }
        }));
    }

    public static final PostContent.Element y(ChatMessageChunk chatMessageChunk) {
        Intrinsics.j(chatMessageChunk, "chunk");
        return chatMessageChunk.getMention() != null ? new PostContent.UserElement(chatMessageChunk.getMention().getUserId(), (String) null, 2, (DefaultConstructorMarker) null) : new PostContent.TextElement(chatMessageChunk.getMessage().toString(), (String) null, 2, (DefaultConstructorMarker) null);
    }

    @JvmOverloads
    public static final CharSequence z(ChatMessage chatMessage, boolean z, boolean z2, C2730t c2730t, boolean z3, boolean z4, boolean z5) {
        CharSequence charSequenceF;
        MentionAt mention;
        Friend friendB;
        SpannableString spannableString;
        List listEmptyList;
        Intrinsics.j(chatMessage, "<this>");
        if (z5) {
            List<Spoiler> listG = chatMessage.g();
            CharSequence charSequenceF2 = chatMessage.getMessage();
            List<Mention> listE = chatMessage.e();
            if (listE != null) {
                listEmptyList = new ArrayList();
                Iterator<T> it = listE.iterator();
                while (it.hasNext()) {
                    kotlin.collections.l.addAll(listEmptyList, ((Mention) it.next()).b());
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            charSequenceF = Io.h.g(listG, charSequenceF2, listEmptyList);
        } else {
            charSequenceF = chatMessage.getMessage();
        }
        List<Mention> listE2 = chatMessage.e();
        if ((listE2 == null || listE2.isEmpty()) && chatMessage.getAiChatbotShortcutInfo() == null) {
            return charSequenceF;
        }
        List<Integer> listM = m(charSequenceF, chatMessage.e());
        List<ChatMessageChunk> listL = l(charSequenceF, chatMessage.e());
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(charSequenceF);
            Iterator<T> it2 = listM.iterator();
            int i = 0;
            while (it2.hasNext()) {
                int i2 = i + 1;
                int iIntValue = ((Number) it2.next()).intValue();
                ChatMessageChunk chatMessageChunk = (ChatMessageChunk) CollectionsKt.getOrNull(listL, i);
                if (chatMessageChunk != null && (mention = chatMessageChunk.getMention()) != null) {
                    if (z2) {
                        friendB = fO.e.a.d(mention.getUserId(), c2730t != null ? c2730t.getLinkId() : -1L);
                        if (friendB == null) {
                            friendB = Friend.INSTANCE.d(mention.getUserId());
                        }
                    } else {
                        friendB = fO.e.a.b(c2730t != null ? c2730t.getId() : 0L, mention.getUserId());
                    }
                    String strL = o.l.a(c2730t, friendB).l();
                    if (z4) {
                        spannableString = new SpannableString("@" + H2.d(strL));
                    } else {
                        spannableString = new SpannableString("@" + strL);
                    }
                    spannableString.setSpan(new e(), 0, spannableString.length(), 33);
                    if (z) {
                        spannableString.setSpan(new f(c2730t, z2, friendB), 0, spannableString.length(), 33);
                    }
                    spannableString.setSpan(new g(mention), 0, spannableString.length(), 33);
                    if (z3 && friendB.u()) {
                        spannableString.setSpan(new p(), 0, spannableString.length(), 33);
                    }
                    spannableStringBuilder.replace(iIntValue, chatMessageChunk.getMessage().length() + iIntValue, (CharSequence) spannableString);
                }
                i = i2;
            }
            com.kakao.talk.chatbot.b.d(spannableStringBuilder, chatMessage.getAiChatbotShortcutInfo());
            return new SpannedString(spannableStringBuilder);
        } catch (Exception e2) {
            InterfaceC1569i.a.a(C1560c.a, new MentionNonCrashException(e2), null, 2, null);
            return chatMessage.getMessage();
        }
    }
}
