package com.kakao.talk.drawer.expiring;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00060\u0001j\u0002`\u0002:\b\u0007\b\t\n\u000b\f\r\u000eB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\b\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "message", "", "<init>", "(Ljava/lang/String;)V", "DeniedAppVersion", "NonTargetUser", "SkippedByMinInterval", "SkippedByAlertTimeNotReached", "MediaBackupActive", "NotEnoughMediaCount", "EmptyMedia", "CannotCollectPastTime", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$CannotCollectPastTime;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$DeniedAppVersion;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$EmptyMedia;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$MediaBackupActive;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$NonTargetUser;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$NotEnoughMediaCount;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$SkippedByAlertTimeNotReached;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$SkippedByMinInterval;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class ExpiringMediaException extends IllegalStateException {

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$CannotCollectPastTime;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CannotCollectPastTime extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CannotCollectPastTime(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$DeniedAppVersion;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeniedAppVersion extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeniedAppVersion(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$EmptyMedia;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class EmptyMedia extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EmptyMedia(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$MediaBackupActive;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MediaBackupActive extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MediaBackupActive(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$NonTargetUser;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NonTargetUser extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NonTargetUser(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$NotEnoughMediaCount;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class NotEnoughMediaCount extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotEnoughMediaCount(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$SkippedByAlertTimeNotReached;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SkippedByAlertTimeNotReached extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SkippedByAlertTimeNotReached(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaConditionChecker.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ExpiringMediaException$SkippedByMinInterval;", "Lcom/kakao/talk/drawer/expiring/ExpiringMediaException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SkippedByMinInterval extends ExpiringMediaException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SkippedByMinInterval(String str) {
            super(str, null);
            Intrinsics.j(str, "message");
        }
    }

    public /* synthetic */ ExpiringMediaException(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    public ExpiringMediaException(String str) {
        super(str);
    }
}
