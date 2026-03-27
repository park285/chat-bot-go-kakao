package com.kakao.talk.bubble.plusleverage.model;

import My0.o;
import Ry0.C2530i;
import Ry0.C2534m;
import com.kakao.talk.bubble.exception.UnsupportedVersionException;
import com.kakao.talk.bubble.plusleverage.model.component.PlusKakaoLinkInfo;
import com.kakao.talk.bubble.plusleverage.model.content.PlusCarouselContent;
import com.kakao.talk.bubble.plusleverage.model.content.PlusUnknownContent;
import com.kakao.talk.bubble.plusleverage.model.content.calendar.PlusCalendarContent;
import com.kakao.talk.log.noncrash.IllegalAttachmentException;
import com.kakao.talk.log.noncrash.OmittedAttachmentException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: PlusLeverageAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o(with = C2530i.class)
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\"\b\u0007\u0018\u0000 32\u00020\u0001:\u00013BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0011\u0010\u0015\u0012\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\u0010\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\"\u0012\u0004\b'\u0010\u0010\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010(\u0012\u0004\b-\u0010\u0010\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010.\u0012\u0004\b2\u0010\u0010\u001a\u0004\b\u001b\u0010/\"\u0004\b0\u00101¨\u00064"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "leverageInfo", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "content", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;", "link", "Lkotlinx/serialization/json/JsonElement;", "mwk", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;", "cal", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;Lkotlinx/serialization/json/JsonElement;Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;)V", "", "g", "()V", "a", "", "toString", "()Ljava/lang/String;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "d", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;", "setLeverageInfo", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageInfo;)V", "getLeverageInfo$annotations", "b", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "c", "()Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "setContent", "(Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;)V", "getContent$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;", "e", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;", "setLink", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusKakaoLinkInfo;)V", "getLink$annotations", "Lkotlinx/serialization/json/JsonElement;", "f", "()Lkotlinx/serialization/json/JsonElement;", "setMwk", "(Lkotlinx/serialization/json/JsonElement;)V", "getMwk$annotations", "Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;", "()Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;", "setCal", "(Lcom/kakao/talk/bubble/plusleverage/model/content/calendar/PlusCalendarContent;)V", "getCal$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusLeverageAttachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public PlusLeverageInfo leverageInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusContent content;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusKakaoLinkInfo link;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public JsonElement mwk;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public PlusCalendarContent cal;

    /* JADX INFO: compiled from: PlusLeverageAttachment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusLeverageAttachment> serializer() {
            return C2530i.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PlusLeverageAttachment() {
        this(null, null, null, null, null, 31, null);
    }

    public final void a() {
        PlusLeverageInfo plusLeverageInfo;
        PlusCalendarContent plusCalendarContent = this.cal;
        if (plusCalendarContent == null || (plusLeverageInfo = this.leverageInfo) == null) {
            return;
        }
        plusLeverageInfo.X(plusCalendarContent.c());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PlusCalendarContent getCal() {
        return this.cal;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PlusContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PlusLeverageInfo getLeverageInfo() {
        return this.leverageInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PlusKakaoLinkInfo getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final JsonElement getMwk() {
        return this.mwk;
    }

    public final void g() throws UnsupportedVersionException, OmittedAttachmentException, IllegalAttachmentException {
        PlusLeverageInfo plusLeverageInfo = this.leverageInfo;
        PlusContent plusContent = this.content;
        if ((plusLeverageInfo != null && plusLeverageInfo.R() && !C2534m.f(plusLeverageInfo)) || (plusContent instanceof PlusUnknownContent)) {
            throw new UnsupportedVersionException();
        }
        if (plusLeverageInfo != null && plusLeverageInfo.R() && plusContent != null && plusContent.e()) {
            if ((plusContent instanceof PlusCarouselContent) && ((PlusCarouselContent) plusContent).v()) {
                throw new UnsupportedVersionException();
            }
        } else {
            PlusLeverageInfo plusLeverageInfo2 = this.leverageInfo;
            if (plusLeverageInfo2 != null && plusLeverageInfo2.A()) {
                throw new OmittedAttachmentException();
            }
            throw new IllegalAttachmentException();
        }
    }

    public String toString() {
        try {
            return C2534m.m().b(C2530i.a, this);
        } catch (Exception unused) {
            return "";
        }
    }

    public PlusLeverageAttachment(PlusLeverageInfo plusLeverageInfo, PlusContent plusContent, PlusKakaoLinkInfo plusKakaoLinkInfo, JsonElement jsonElement, PlusCalendarContent plusCalendarContent) {
        this.leverageInfo = plusLeverageInfo;
        this.content = plusContent;
        this.link = plusKakaoLinkInfo;
        this.mwk = jsonElement;
        this.cal = plusCalendarContent;
    }

    public /* synthetic */ PlusLeverageAttachment(PlusLeverageInfo plusLeverageInfo, PlusContent plusContent, PlusKakaoLinkInfo plusKakaoLinkInfo, JsonElement jsonElement, PlusCalendarContent plusCalendarContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusLeverageInfo, (i & 2) != 0 ? null : plusContent, (i & 4) != 0 ? null : plusKakaoLinkInfo, (i & 8) != 0 ? null : jsonElement, (i & 16) != 0 ? null : plusCalendarContent);
    }
}
