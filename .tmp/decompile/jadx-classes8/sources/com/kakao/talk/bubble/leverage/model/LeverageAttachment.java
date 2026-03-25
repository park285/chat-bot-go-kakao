package com.kakao.talk.bubble.leverage.model;

import My0.o;
import Ry0.C1110i;
import Ry0.C1118q;
import com.kakao.talk.bubble.exception.UnsupportedVersionException;
import com.kakao.talk.bubble.leverage.model.component.KakaoLinkInfo;
import com.kakao.talk.bubble.leverage.model.content.CarouselContent;
import com.kakao.talk.bubble.leverage.model.content.NotiContent;
import com.kakao.talk.bubble.leverage.model.content.UnknownContent;
import com.kakao.talk.bubble.leverage.model.content.calendar.CalendarContent;
import com.kakao.talk.log.noncrash.IllegalAttachmentException;
import com.kakao.talk.log.noncrash.OmittedAttachmentException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: LeverageAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o(with = C1110i.class)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\b\u0087\b\u0018\u0000 :2\u00020\u0001:\u0001:BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u001c\u0012\u0004\b!\u0010\u0010\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010#\u0012\u0004\b(\u0010\u0010\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010)\u0012\u0004\b.\u0010\u0010\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010/\u0012\u0004\b4\u0010\u0010\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b*\u00105\u0012\u0004\b9\u0010\u0010\u001a\u0004\b\"\u00106\"\u0004\b7\u00108¨\u0006;"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "leverageInfo", "Lcom/kakao/talk/bubble/leverage/model/Content;", "content", "Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;", "link", "Lkotlinx/serialization/json/JsonElement;", "mwk", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;", "cal", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;Lcom/kakao/talk/bubble/leverage/model/Content;Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;Lkotlinx/serialization/json/JsonElement;Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;)V", "", "g", "()V", "a", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "d", "()Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "setLeverageInfo", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;)V", "getLeverageInfo$annotations", "b", "Lcom/kakao/talk/bubble/leverage/model/Content;", "c", "()Lcom/kakao/talk/bubble/leverage/model/Content;", "setContent", "(Lcom/kakao/talk/bubble/leverage/model/Content;)V", "getContent$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;", "e", "()Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/KakaoLinkInfo;)V", "getLink$annotations", "Lkotlinx/serialization/json/JsonElement;", "f", "()Lkotlinx/serialization/json/JsonElement;", "setMwk", "(Lkotlinx/serialization/json/JsonElement;)V", "getMwk$annotations", "Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;", "()Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;", "setCal", "(Lcom/kakao/talk/bubble/leverage/model/content/calendar/CalendarContent;)V", "getCal$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LeverageAttachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public LeverageInfo leverageInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Content content;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public KakaoLinkInfo link;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public JsonElement mwk;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public CalendarContent cal;

    /* JADX INFO: compiled from: LeverageAttachment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<LeverageAttachment> serializer() {
            return C1110i.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public LeverageAttachment() {
        this(null, null, null, null, null, 31, null);
    }

    public final void a() {
        CalendarContent calendarContent = this.cal;
        if (calendarContent != null) {
            Content content = this.content;
            Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.NotiContent");
            this.content = calendarContent.b((NotiContent) content);
        }
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CalendarContent getCal() {
        return this.cal;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Content getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LeverageInfo getLeverageInfo() {
        return this.leverageInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final KakaoLinkInfo getLink() {
        return this.link;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeverageAttachment)) {
            return false;
        }
        LeverageAttachment leverageAttachment = (LeverageAttachment) other;
        return Intrinsics.e(this.leverageInfo, leverageAttachment.leverageInfo) && Intrinsics.e(this.content, leverageAttachment.content) && Intrinsics.e(this.link, leverageAttachment.link) && Intrinsics.e(this.mwk, leverageAttachment.mwk) && Intrinsics.e(this.cal, leverageAttachment.cal);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final JsonElement getMwk() {
        return this.mwk;
    }

    public final void g() throws UnsupportedVersionException, OmittedAttachmentException, IllegalAttachmentException {
        LeverageInfo leverageInfo = this.leverageInfo;
        Content content = this.content;
        if ((leverageInfo != null && leverageInfo.T() && !C1118q.k(leverageInfo)) || (content instanceof UnknownContent)) {
            throw new UnsupportedVersionException();
        }
        if (leverageInfo != null && leverageInfo.T() && content != null && content.e()) {
            if ((content instanceof CarouselContent) && ((CarouselContent) content).v()) {
                throw new UnsupportedVersionException();
            }
        } else {
            LeverageInfo leverageInfo2 = this.leverageInfo;
            if (leverageInfo2 != null && leverageInfo2.w()) {
                throw new OmittedAttachmentException();
            }
            throw new IllegalAttachmentException();
        }
    }

    public int hashCode() {
        LeverageInfo leverageInfo = this.leverageInfo;
        int iHashCode = (leverageInfo == null ? 0 : leverageInfo.hashCode()) * 31;
        Content content = this.content;
        int iHashCode2 = (iHashCode + (content == null ? 0 : content.hashCode())) * 31;
        KakaoLinkInfo kakaoLinkInfo = this.link;
        int iHashCode3 = (iHashCode2 + (kakaoLinkInfo == null ? 0 : kakaoLinkInfo.hashCode())) * 31;
        JsonElement jsonElement = this.mwk;
        int iHashCode4 = (iHashCode3 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        CalendarContent calendarContent = this.cal;
        return iHashCode4 + (calendarContent != null ? calendarContent.hashCode() : 0);
    }

    public String toString() {
        try {
            return C1118q.q().b(C1110i.a, this);
        } catch (Exception unused) {
            return "";
        }
    }

    public LeverageAttachment(LeverageInfo leverageInfo, Content content, KakaoLinkInfo kakaoLinkInfo, JsonElement jsonElement, CalendarContent calendarContent) {
        this.leverageInfo = leverageInfo;
        this.content = content;
        this.link = kakaoLinkInfo;
        this.mwk = jsonElement;
        this.cal = calendarContent;
    }

    public /* synthetic */ LeverageAttachment(LeverageInfo leverageInfo, Content content, KakaoLinkInfo kakaoLinkInfo, JsonElement jsonElement, CalendarContent calendarContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : leverageInfo, (i & 2) != 0 ? null : content, (i & 4) != 0 ? null : kakaoLinkInfo, (i & 8) != 0 ? null : jsonElement, (i & 16) != 0 ? null : calendarContent);
    }
}
