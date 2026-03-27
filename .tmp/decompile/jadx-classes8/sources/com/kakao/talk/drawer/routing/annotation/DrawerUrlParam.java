package com.kakao.talk.drawer.routing.annotation;

import com.kakao.talk.drawer.routing.DrawerURLChannel;
import com.kakao.talk.drawer.routing.DrawerURLObject;
import com.kakao.talk.drawer.routing.DrawerURLSource;
import com.kakao.talk.drawer.routing.DrawerURLTarget;
import com.kakao.talk.drawer.routing.DrawerURLType;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;

/* JADX INFO: compiled from: DrawerUrlAnnotation.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Target({ElementType.METHOD})
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\u0002\u0018\u00002\u00020\u0001B,\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000bR\u000f\u0010\u0002\u001a\u00020\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\fR\u000f\u0010\u0004\u001a\u00020\u0005¢\u0006\u0006\u001a\u0004\b\u0004\u0010\rR\u000f\u0010\u0006\u001a\u00020\u0007¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u000eR\u000f\u0010\b\u001a\u00020\t¢\u0006\u0006\u001a\u0004\b\b\u0010\u000fR\u000f\u0010\n\u001a\u00020\u000b¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/drawer/routing/annotation/DrawerUrlParam;", "", "target", "Lcom/kakao/talk/drawer/routing/DrawerURLTarget;", "src", "Lcom/kakao/talk/drawer/routing/DrawerURLSource;", "ch", "Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "obj", "Lcom/kakao/talk/drawer/routing/DrawerURLObject;", "type", "Lcom/kakao/talk/drawer/routing/DrawerURLType;", "()Lcom/kakao/talk/drawer/routing/DrawerURLTarget;", "()Lcom/kakao/talk/drawer/routing/DrawerURLSource;", "()Lcom/kakao/talk/drawer/routing/DrawerURLChannel;", "()Lcom/kakao/talk/drawer/routing/DrawerURLObject;", "()Lcom/kakao/talk/drawer/routing/DrawerURLType;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@kotlin.annotation.Target
@Retention(RetentionPolicy.RUNTIME)
@kotlin.annotation.Retention
public @interface DrawerUrlParam {
    DrawerURLChannel ch();

    DrawerURLObject obj();

    DrawerURLSource src() default DrawerURLSource.KAKAOTALK;

    DrawerURLTarget target() default DrawerURLTarget.PRODUCT;

    DrawerURLType type();
}
