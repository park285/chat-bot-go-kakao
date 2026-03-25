package com.kakao.talk.bubble.alimtalk.model;

import My0.o;
import Ry0.C0806a;
import Ry0.C0809d;
import com.kakao.talk.bubble.alimtalk.model.content.UnknownContent;
import com.kakao.talk.bubble.exception.UnsupportedVersionException;
import com.kakao.talk.log.noncrash.IllegalAttachmentException;
import com.kakao.talk.log.noncrash.OmittedAttachmentException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: AlimtalkAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o(with = C0806a.class)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\f\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0018\u0010\u0019R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b!\u0010\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R*\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\"\u0012\u0004\b&\u0010\f\u001a\u0004\b\u001b\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "", "", "ackReceiveKey", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "info", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "content", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;)V", "", "d", "()V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "setAckReceiveKey", "(Ljava/lang/String;)V", "getAckReceiveKey$annotations", "b", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "c", "()Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "setInfo", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;)V", "getInfo$annotations", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "()Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;", "setContent", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkContent;)V", "getContent$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AlimtalkAttachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String ackReceiveKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AlimtalkInfo info;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AlimtalkContent content;

    /* JADX INFO: compiled from: AlimtalkAttachment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<AlimtalkAttachment> serializer() {
            return C0806a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AlimtalkAttachment() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAckReceiveKey() {
        return this.ackReceiveKey;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final AlimtalkContent getContent() {
        return this.content;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AlimtalkInfo getInfo() {
        return this.info;
    }

    public final void d() throws UnsupportedVersionException, OmittedAttachmentException, IllegalAttachmentException {
        String str;
        AlimtalkInfo alimtalkInfo = this.info;
        AlimtalkContent alimtalkContent = this.content;
        if (alimtalkInfo == null || !alimtalkInfo.p() || alimtalkContent == null || !alimtalkContent.e() || (str = this.ackReceiveKey) == null || StringsKt__StringsKt.z0(str)) {
            if (alimtalkInfo != null && alimtalkInfo.l()) {
                throw new OmittedAttachmentException();
            }
            throw new IllegalAttachmentException();
        }
        if (!alimtalkInfo.o() || (alimtalkContent instanceof UnknownContent)) {
            throw new UnsupportedVersionException();
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlimtalkAttachment)) {
            return false;
        }
        AlimtalkAttachment alimtalkAttachment = (AlimtalkAttachment) other;
        return Intrinsics.e(this.ackReceiveKey, alimtalkAttachment.ackReceiveKey) && Intrinsics.e(this.info, alimtalkAttachment.info) && Intrinsics.e(this.content, alimtalkAttachment.content);
    }

    public int hashCode() {
        String str = this.ackReceiveKey;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        AlimtalkInfo alimtalkInfo = this.info;
        int iHashCode2 = (iHashCode + (alimtalkInfo == null ? 0 : alimtalkInfo.hashCode())) * 31;
        AlimtalkContent alimtalkContent = this.content;
        return iHashCode2 + (alimtalkContent != null ? alimtalkContent.hashCode() : 0);
    }

    public String toString() {
        try {
            return C0809d.d().b(C0806a.a, this);
        } catch (Exception unused) {
            return "";
        }
    }

    public AlimtalkAttachment(String str, AlimtalkInfo alimtalkInfo, AlimtalkContent alimtalkContent) {
        this.ackReceiveKey = str;
        this.info = alimtalkInfo;
        this.content = alimtalkContent;
    }

    public /* synthetic */ AlimtalkAttachment(String str, AlimtalkInfo alimtalkInfo, AlimtalkContent alimtalkContent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : alimtalkInfo, (i & 4) != 0 ? null : alimtalkContent);
    }
}
