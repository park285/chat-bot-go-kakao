package com.kakao.talk.bubble.universal.data.dto;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import xn.i;
import xn.k;
import xn.n;
import xn.s;

/* JADX INFO: compiled from: UniversalLayoutDataDto.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b>\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0003\b \u0001\b\u0087\b\u0018\u0000 \u0085\u00022\u00020\u0001:\u0003p\u0085\u0002B\u0083\b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u00103\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u00108\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010@\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010A\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010D\u001a\u0004\u0018\u00010\u0015\u0012\u0010\b\u0002\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010I\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010J\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010K\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010L\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010N\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010O\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010P\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010R\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010T\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010W\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\bX\u0010YB\u0087\u0007\b\u0010\u0012\u0006\u0010[\u001a\u00020Z\u0012\u0006\u0010\\\u001a\u00020Z\u0012\u0006\u0010]\u001a\u00020Z\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0015\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010/\u001a\u0004\u0018\u00010\u0015\u0012\b\u00100\u001a\u0004\u0018\u00010\u0015\u0012\b\u00101\u001a\u0004\u0018\u00010\u0015\u0012\b\u00102\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u00104\u001a\u0004\u0018\u00010\u0015\u0012\b\u00105\u001a\u0004\u0018\u00010\u0015\u0012\b\u00106\u001a\u0004\u0018\u00010\u0015\u0012\b\u00107\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u00109\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010:\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010;\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010<\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u0010>\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010?\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010@\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010A\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u0010C\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010D\u001a\u0004\u0018\u00010\u0015\u0012\u000e\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t\u0012\b\u0010F\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010G\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010H\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010I\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010J\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010K\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010L\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010M\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010N\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010O\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010P\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010Q\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010R\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010S\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010T\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010U\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010V\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010W\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010_\u001a\u0004\u0018\u00010^¢\u0006\u0004\bX\u0010`J'\u0010g\u001a\u00020f2\u0006\u0010a\u001a\u00020\u00002\u0006\u0010c\u001a\u00020b2\u0006\u0010e\u001a\u00020dH\u0001¢\u0006\u0004\bg\u0010hJ\u0010\u0010i\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bi\u0010jJ\u0010\u0010k\u001a\u00020ZHÖ\u0001¢\u0006\u0004\bk\u0010lJ\u001a\u0010n\u001a\u00020\u001b2\b\u0010m\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bn\u0010oR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010jR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bs\u0010q\u001a\u0004\bt\u0010jR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bu\u0010v\u0012\u0004\by\u0010z\u001a\u0004\bw\u0010xR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b{\u0010|\u0012\u0004\b\u007f\u0010z\u001a\u0004\b}\u0010~R#\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t8\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010q\u001a\u0005\b\u0085\u0001\u0010jR\u001b\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010q\u001a\u0005\b\u0087\u0001\u0010jR\u001b\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010q\u001a\u0005\b\u0089\u0001\u0010jR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u008a\u0001\u0010q\u001a\u0004\bp\u0010jR\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u008b\u0001\u0010q\u001a\u0004\bs\u0010jR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0005\b\u0082\u0001\u0010q\u001a\u0004\bu\u0010jR\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010q\u001a\u0005\b\u008c\u0001\u0010jR\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010q\u001a\u0005\b\u008e\u0001\u0010jR\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010q\u001a\u0005\b\u0090\u0001\u0010jR\u001b\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010q\u001a\u0005\b\u008d\u0001\u0010jR'\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u0012\u0005\b\u0095\u0001\u0010z\u001a\u0006\b\u008f\u0001\u0010\u0094\u0001R'\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0096\u0001\u0010\u0093\u0001\u0012\u0005\b\u0098\u0001\u0010z\u001a\u0006\b\u0097\u0001\u0010\u0094\u0001R'\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0087\u0001\u0010\u0093\u0001\u0012\u0005\b\u009a\u0001\u0010z\u001a\u0006\b\u0099\u0001\u0010\u0094\u0001R\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010q\u001a\u0005\b\u0091\u0001\u0010jR'\u0010\u001a\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u0093\u0001\u0012\u0005\b\u009b\u0001\u0010z\u001a\u0006\b\u0096\u0001\u0010\u0094\u0001R'\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u009c\u0001\u0012\u0005\b\u009e\u0001\u0010z\u001a\u0006\b\u0092\u0001\u0010\u009d\u0001R-\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u009f\u0001\u0010\u0081\u0001\u0012\u0005\b¡\u0001\u0010z\u001a\u0006\b \u0001\u0010\u0083\u0001R'\u0010\u001e\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¢\u0001\u0010\u0093\u0001\u0012\u0005\b¤\u0001\u0010z\u001a\u0006\b£\u0001\u0010\u0094\u0001R'\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¥\u0001\u0010\u0093\u0001\u0012\u0005\b§\u0001\u0010z\u001a\u0006\b¦\u0001\u0010\u0094\u0001R'\u0010 \u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¨\u0001\u0010\u0093\u0001\u0012\u0005\bª\u0001\u0010z\u001a\u0006\b©\u0001\u0010\u0094\u0001R'\u0010!\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b«\u0001\u0010\u0093\u0001\u0012\u0005\b\u00ad\u0001\u0010z\u001a\u0006\b¬\u0001\u0010\u0094\u0001R-\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b®\u0001\u0010\u0081\u0001\u0012\u0005\b°\u0001\u0010z\u001a\u0006\b¯\u0001\u0010\u0083\u0001R'\u0010#\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b±\u0001\u0010\u0093\u0001\u0012\u0005\b³\u0001\u0010z\u001a\u0006\b²\u0001\u0010\u0094\u0001R'\u0010$\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b´\u0001\u0010\u0093\u0001\u0012\u0005\b¶\u0001\u0010z\u001a\u0006\bµ\u0001\u0010\u0094\u0001R'\u0010%\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b·\u0001\u0010\u0093\u0001\u0012\u0005\b¹\u0001\u0010z\u001a\u0006\b¸\u0001\u0010\u0094\u0001R&\u0010&\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\br\u0010\u0093\u0001\u0012\u0005\b»\u0001\u0010z\u001a\u0006\bº\u0001\u0010\u0094\u0001R\u001b\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010q\u001a\u0005\b¼\u0001\u0010jR-\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b½\u0001\u0010\u0081\u0001\u0012\u0005\b¾\u0001\u0010z\u001a\u0006\b½\u0001\u0010\u0083\u0001R'\u0010)\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¿\u0001\u0010\u0093\u0001\u0012\u0005\bÁ\u0001\u0010z\u001a\u0006\bÀ\u0001\u0010\u0094\u0001R'\u0010*\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÂ\u0001\u0010\u0093\u0001\u0012\u0005\bÄ\u0001\u0010z\u001a\u0006\bÃ\u0001\u0010\u0094\u0001R'\u0010+\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÅ\u0001\u0010\u0093\u0001\u0012\u0005\bÆ\u0001\u0010z\u001a\u0006\bÂ\u0001\u0010\u0094\u0001R'\u0010,\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÇ\u0001\u0010\u0093\u0001\u0012\u0005\bÈ\u0001\u0010z\u001a\u0006\bÅ\u0001\u0010\u0094\u0001R-\u0010-\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÉ\u0001\u0010\u0081\u0001\u0012\u0005\bÊ\u0001\u0010z\u001a\u0006\bÇ\u0001\u0010\u0083\u0001R'\u0010.\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bË\u0001\u0010\u0093\u0001\u0012\u0005\bÍ\u0001\u0010z\u001a\u0006\bÌ\u0001\u0010\u0094\u0001R'\u0010/\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÎ\u0001\u0010\u0093\u0001\u0012\u0005\bÏ\u0001\u0010z\u001a\u0006\bÎ\u0001\u0010\u0094\u0001R'\u00100\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÌ\u0001\u0010\u0093\u0001\u0012\u0005\bÐ\u0001\u0010z\u001a\u0006\bÉ\u0001\u0010\u0094\u0001R'\u00101\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÃ\u0001\u0010\u0093\u0001\u0012\u0005\bÑ\u0001\u0010z\u001a\u0006\bË\u0001\u0010\u0094\u0001R\u001b\u00102\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bÀ\u0001\u0010q\u001a\u0005\b¿\u0001\u0010jR-\u00103\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÒ\u0001\u0010\u0081\u0001\u0012\u0005\bÔ\u0001\u0010z\u001a\u0006\bÓ\u0001\u0010\u0083\u0001R'\u00104\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÕ\u0001\u0010\u0093\u0001\u0012\u0005\b×\u0001\u0010z\u001a\u0006\bÖ\u0001\u0010\u0094\u0001R'\u00105\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bØ\u0001\u0010\u0093\u0001\u0012\u0005\bÚ\u0001\u0010z\u001a\u0006\bÙ\u0001\u0010\u0094\u0001R'\u00106\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÛ\u0001\u0010\u0093\u0001\u0012\u0005\bÝ\u0001\u0010z\u001a\u0006\bÜ\u0001\u0010\u0094\u0001R'\u00107\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÞ\u0001\u0010\u0093\u0001\u0012\u0005\bà\u0001\u0010z\u001a\u0006\bß\u0001\u0010\u0094\u0001R-\u00108\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bá\u0001\u0010\u0081\u0001\u0012\u0005\bã\u0001\u0010z\u001a\u0006\bâ\u0001\u0010\u0083\u0001R'\u00109\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bä\u0001\u0010\u0093\u0001\u0012\u0005\bæ\u0001\u0010z\u001a\u0006\bå\u0001\u0010\u0094\u0001R'\u0010:\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bç\u0001\u0010\u0093\u0001\u0012\u0005\bé\u0001\u0010z\u001a\u0006\bè\u0001\u0010\u0094\u0001R'\u0010;\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u0090\u0001\u0010\u0093\u0001\u0012\u0005\bë\u0001\u0010z\u001a\u0006\bê\u0001\u0010\u0094\u0001R'\u0010<\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÓ\u0001\u0010\u0093\u0001\u0012\u0005\bí\u0001\u0010z\u001a\u0006\bì\u0001\u0010\u0094\u0001R-\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÜ\u0001\u0010\u0081\u0001\u0012\u0005\bî\u0001\u0010z\u001a\u0006\b\u0080\u0001\u0010\u0083\u0001R'\u0010>\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bß\u0001\u0010\u0093\u0001\u0012\u0005\bï\u0001\u0010z\u001a\u0006\b\u008a\u0001\u0010\u0094\u0001R'\u0010?\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bâ\u0001\u0010\u0093\u0001\u0012\u0005\bð\u0001\u0010z\u001a\u0006\b\u0088\u0001\u0010\u0094\u0001R'\u0010@\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bê\u0001\u0010\u0093\u0001\u0012\u0005\bñ\u0001\u0010z\u001a\u0006\b\u0084\u0001\u0010\u0094\u0001R'\u0010A\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bì\u0001\u0010\u0093\u0001\u0012\u0005\bò\u0001\u0010z\u001a\u0006\b\u0086\u0001\u0010\u0094\u0001R-\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bè\u0001\u0010\u0081\u0001\u0012\u0005\bó\u0001\u0010z\u001a\u0006\b\u009f\u0001\u0010\u0083\u0001R'\u0010C\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bå\u0001\u0010\u0093\u0001\u0012\u0005\bô\u0001\u0010z\u001a\u0006\b¢\u0001\u0010\u0094\u0001R'\u0010D\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÙ\u0001\u0010\u0093\u0001\u0012\u0005\bõ\u0001\u0010z\u001a\u0006\b®\u0001\u0010\u0094\u0001R-\u0010E\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bÖ\u0001\u0010\u0081\u0001\u0012\u0005\bö\u0001\u0010z\u001a\u0006\b¥\u0001\u0010\u0083\u0001R'\u0010F\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b \u0001\u0010\u0093\u0001\u0012\u0005\b÷\u0001\u0010z\u001a\u0006\b¨\u0001\u0010\u0094\u0001R'\u0010G\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¼\u0001\u0010\u0093\u0001\u0012\u0005\bø\u0001\u0010z\u001a\u0006\b«\u0001\u0010\u0094\u0001R\u001b\u0010H\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b©\u0001\u0010q\u001a\u0005\b\u008b\u0001\u0010jR\u001b\u0010I\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b¬\u0001\u0010q\u001a\u0005\bù\u0001\u0010jR'\u0010J\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¯\u0001\u0010\u0093\u0001\u0012\u0005\bû\u0001\u0010z\u001a\u0006\bú\u0001\u0010\u0094\u0001R'\u0010K\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bº\u0001\u0010\u009c\u0001\u0012\u0005\bý\u0001\u0010z\u001a\u0006\bü\u0001\u0010\u009d\u0001R\u001b\u0010L\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bµ\u0001\u0010q\u001a\u0005\b±\u0001\u0010jR'\u0010M\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b²\u0001\u0010\u0093\u0001\u0012\u0005\bþ\u0001\u0010z\u001a\u0006\b·\u0001\u0010\u0094\u0001R'\u0010N\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b¦\u0001\u0010\u009c\u0001\u0012\u0005\bÿ\u0001\u0010z\u001a\u0006\b´\u0001\u0010\u009d\u0001R\u001b\u0010O\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\b£\u0001\u0010q\u001a\u0005\bä\u0001\u0010jR'\u0010P\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\b\u008c\u0001\u0010\u0093\u0001\u0012\u0005\b\u0080\u0002\u0010z\u001a\u0006\bç\u0001\u0010\u0094\u0001R\u001a\u0010Q\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0004\b}\u0010q\u001a\u0005\bÞ\u0001\u0010jR&\u0010R\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\bt\u0010\u0093\u0001\u0012\u0005\b\u0081\u0002\u0010z\u001a\u0006\bá\u0001\u0010\u0094\u0001R\u001a\u0010S\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\r\n\u0004\bw\u0010q\u001a\u0005\bØ\u0001\u0010jR'\u0010T\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bù\u0001\u0010\u0093\u0001\u0012\u0005\b\u0082\u0002\u0010z\u001a\u0006\bÛ\u0001\u0010\u0094\u0001R\u001b\u0010U\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u000e\n\u0005\bü\u0001\u0010q\u001a\u0005\bÒ\u0001\u0010jR'\u0010V\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0017\n\u0006\bú\u0001\u0010\u0093\u0001\u0012\u0005\b\u0083\u0002\u0010z\u001a\u0006\bÕ\u0001\u0010\u0094\u0001R%\u0010W\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0015\n\u0005\bg\u0010\u0093\u0001\u0012\u0005\b\u0084\u0002\u0010z\u001a\u0005\b{\u0010\u0094\u0001¨\u0006\u0086\u0002"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "", "", "id", "type", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "value", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "style", "", "children", "direction", "flexDirection", "justifyContent", "alignContent", "alignItems", "alignSelf", "positionType", "flexWrap", "overflow", "display", "", "flex", "flexGrow", "flexShrink", "flexBasis", "flexBasisPercent", "", "flexBasisAuto", "position", "positionTop", "positionRight", "positionBottom", "positionLeft", "positionPercent", "positionPercentTop", "positionPercentRight", "positionPercentBottom", "positionPercentLeft", "positionAuto", "margin", "marginTop", "marginRight", "marginBottom", "marginLeft", "marginPercent", "marginPercentTop", "marginPercentRight", "marginPercentBottom", "marginPercentLeft", "marginAuto", "padding", "paddingTop", "paddingRight", "paddingBottom", "paddingLeft", "paddingPercent", "paddingPercentTop", "paddingPercentRight", "paddingPercentBottom", "paddingPercentLeft", "border", "borderTop", "borderRight", "borderBottom", "borderLeft", "gap", "gapColumn", "gapRow", "gapPercent", "gapPercentColumn", "gapPercentRow", "boxSizing", "width", "widthPercent", "widthAuto", "height", "heightPercent", "heightAuto", "minWidth", "minWidthPercent", "minHeight", "minHeightPercent", "maxWidth", "maxWidthPercent", "maxHeight", "maxHeightPercent", "aspectRatio", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;)V", "", "seen0", "seen1", "seen2", "LQy0/T0;", "serializationConstructorMarker", "(IIILjava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/util/List;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "B0", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "E", "b", "w0", "c", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "x0", "()Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "getValue$annotations", "()V", "d", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "v0", "()Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "getStyle$annotations", "e", "Ljava/util/List;", "k", "()Ljava/util/List;", "f", "l", "g", "r", "h", "F", "i", "j", "u0", "m", "u", "n", "Z", "o", "p", "Ljava/lang/Float;", "()Ljava/lang/Float;", "getFlex$annotations", "q", "s", "getFlexGrow$annotations", "t", "getFlexShrink$annotations", "getFlexBasisPercent$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getFlexBasisAuto$annotations", "v", "k0", "getPosition$annotations", "w", "t0", "getPositionTop$annotations", "x", "s0", "getPositionRight$annotations", "y", "m0", "getPositionBottom$annotations", "z", "n0", "getPositionLeft$annotations", "A", "o0", "getPositionPercent$annotations", "B", "r0", "getPositionPercentTop$annotations", "C", "q0", "getPositionPercentRight$annotations", "D", "getPositionPercentBottom", "getPositionPercentBottom$annotations", "p0", "getPositionPercentLeft$annotations", "l0", "G", "getMargin$annotations", "H", "Q", "getMarginTop$annotations", "I", "P", "getMarginRight$annotations", "J", "getMarginBottom$annotations", "K", "getMarginLeft$annotations", "L", "getMarginPercent$annotations", "M", "O", "getMarginPercentTop$annotations", "N", "getMarginPercentRight$annotations", "getMarginPercentBottom$annotations", "getMarginPercentLeft$annotations", "R", "a0", "getPadding$annotations", "S", "j0", "getPaddingTop$annotations", "T", "i0", "getPaddingRight$annotations", "U", "b0", "getPaddingBottom$annotations", "V", "c0", "getPaddingLeft$annotations", "W", "d0", "getPaddingPercent$annotations", "X", "h0", "getPaddingPercentTop$annotations", "Y", "g0", "getPaddingPercentRight$annotations", "e0", "getPaddingPercentBottom$annotations", "f0", "getPaddingPercentLeft$annotations", "getBorder$annotations", "getBorderTop$annotations", "getBorderRight$annotations", "getBorderBottom$annotations", "getBorderLeft$annotations", "getGap$annotations", "getGapColumn$annotations", "getGapRow$annotations", "getGapPercent$annotations", "getGapPercentColumn$annotations", "getGapPercentRow$annotations", "y0", "A0", "getWidthPercent$annotations", "z0", "getWidthAuto$annotations", "getHeightPercent$annotations", "getHeightAuto$annotations", "getMinWidthPercent$annotations", "getMinHeightPercent$annotations", "getMaxWidthPercent$annotations", "getMaxHeightPercent$annotations", "getAspectRatio$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalLayoutDataDto {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public final List<Float> positionPercent;

    /* JADX INFO: renamed from: A0, reason: from kotlin metadata and from toString */
    public final Float maxHeightPercent;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public final Float positionPercentTop;

    /* JADX INFO: renamed from: B0, reason: from kotlin metadata and from toString */
    public final Float aspectRatio;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public final Float positionPercentRight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public final Float positionPercentBottom;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public final Float positionPercentLeft;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public final String positionAuto;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public final List<Float> margin;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final Float marginTop;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final Float marginRight;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    public final Float marginBottom;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    public final Float marginLeft;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    public final List<Float> marginPercent;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    public final Float marginPercentTop;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata and from toString */
    public final Float marginPercentRight;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata and from toString */
    public final Float marginPercentBottom;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata and from toString */
    public final Float marginPercentLeft;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata and from toString */
    public final String marginAuto;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata and from toString */
    public final List<Float> padding;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata and from toString */
    public final Float paddingTop;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata and from toString */
    public final Float paddingRight;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata and from toString */
    public final Float paddingBottom;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata and from toString */
    public final Float paddingLeft;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata and from toString */
    public final List<Float> paddingPercent;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata and from toString */
    public final Float paddingPercentTop;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata and from toString */
    public final Float paddingPercentRight;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata and from toString */
    public final Float paddingPercentBottom;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: a0, reason: from kotlin metadata and from toString */
    public final Float paddingPercentLeft;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: b0, reason: from kotlin metadata and from toString */
    public final List<Float> border;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final UniversalContentDataDto value;

    /* JADX INFO: renamed from: c0, reason: from kotlin metadata and from toString */
    public final Float borderTop;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final UniversalStyleDataDto style;

    /* JADX INFO: renamed from: d0, reason: from kotlin metadata and from toString */
    public final Float borderRight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<UniversalLayoutDataDto> children;

    /* JADX INFO: renamed from: e0, reason: from kotlin metadata and from toString */
    public final Float borderBottom;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String direction;

    /* JADX INFO: renamed from: f0, reason: from kotlin metadata and from toString */
    public final Float borderLeft;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String flexDirection;

    /* JADX INFO: renamed from: g0, reason: from kotlin metadata and from toString */
    public final List<Float> gap;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String justifyContent;

    /* JADX INFO: renamed from: h0, reason: from kotlin metadata and from toString */
    public final Float gapColumn;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String alignContent;

    /* JADX INFO: renamed from: i0, reason: from kotlin metadata and from toString */
    public final Float gapRow;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String alignItems;

    /* JADX INFO: renamed from: j0, reason: from kotlin metadata and from toString */
    public final List<Float> gapPercent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String alignSelf;

    /* JADX INFO: renamed from: k0, reason: from kotlin metadata and from toString */
    public final Float gapPercentColumn;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final String positionType;

    /* JADX INFO: renamed from: l0, reason: from kotlin metadata and from toString */
    public final Float gapPercentRow;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String flexWrap;

    /* JADX INFO: renamed from: m0, reason: from kotlin metadata and from toString */
    public final String boxSizing;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final String overflow;

    /* JADX INFO: renamed from: n0, reason: from kotlin metadata and from toString */
    public final String width;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final String display;

    /* JADX INFO: renamed from: o0, reason: from kotlin metadata and from toString */
    public final Float widthPercent;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final Float flex;

    /* JADX INFO: renamed from: p0, reason: from kotlin metadata and from toString */
    public final Boolean widthAuto;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public final Float flexGrow;

    /* JADX INFO: renamed from: q0, reason: from kotlin metadata and from toString */
    public final String height;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public final Float flexShrink;

    /* JADX INFO: renamed from: r0, reason: from kotlin metadata and from toString */
    public final Float heightPercent;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public final String flexBasis;

    /* JADX INFO: renamed from: s0, reason: from kotlin metadata and from toString */
    public final Boolean heightAuto;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public final Float flexBasisPercent;

    /* JADX INFO: renamed from: t0, reason: from kotlin metadata and from toString */
    public final String minWidth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public final Boolean flexBasisAuto;

    /* JADX INFO: renamed from: u0, reason: from kotlin metadata and from toString */
    public final Float minWidthPercent;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public final List<Float> position;

    /* JADX INFO: renamed from: v0, reason: from kotlin metadata and from toString */
    public final String minHeight;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public final Float positionTop;

    /* JADX INFO: renamed from: w0, reason: from kotlin metadata and from toString */
    public final Float minHeightPercent;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public final Float positionRight;

    /* JADX INFO: renamed from: x0, reason: from kotlin metadata and from toString */
    public final String maxWidth;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public final Float positionBottom;

    /* JADX INFO: renamed from: y0, reason: from kotlin metadata and from toString */
    public final Float maxWidthPercent;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public final Float positionLeft;

    /* JADX INFO: renamed from: z0, reason: from kotlin metadata and from toString */
    public final String maxHeight;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int C0 = 8;

    /* JADX INFO: compiled from: UniversalLayoutDataDto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalLayoutDataDto> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: UniversalLayoutDataDto.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<UniversalLayoutDataDto> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.universal.data.dto.UniversalLayoutDataDto", aVar, 80);
            j0.p("id", true);
            j0.p("type", true);
            j0.p("value", true);
            j0.p("style", true);
            j0.p("children", true);
            j0.p("direction", true);
            j0.p("flexDirection", true);
            j0.p("justifyContent", true);
            j0.p("alignContent", true);
            j0.p("alignItems", true);
            j0.p("alignSelf", true);
            j0.p("positionType", true);
            j0.p("flexWrap", true);
            j0.p("overflow", true);
            j0.p("display", true);
            j0.p("flex", true);
            j0.p("flexGrow", true);
            j0.p("flexShrink", true);
            j0.p("flexBasis", true);
            j0.p("flexBasisPercent", true);
            j0.p("flexBasisAuto", true);
            j0.p("position", true);
            j0.p("positionTop", true);
            j0.p("positionRight", true);
            j0.p("positionBottom", true);
            j0.p("positionLeft", true);
            j0.p("positionPercent", true);
            j0.p("positionPercentTop", true);
            j0.p("positionPercentRight", true);
            j0.p("positionPercentBottom", true);
            j0.p("positionPercentLeft", true);
            j0.p("positionAuto", true);
            j0.p("margin", true);
            j0.p("marginTop", true);
            j0.p("marginRight", true);
            j0.p("marginBottom", true);
            j0.p("marginLeft", true);
            j0.p("marginPercent", true);
            j0.p("marginPercentTop", true);
            j0.p("marginPercentRight", true);
            j0.p("marginPercentBottom", true);
            j0.p("marginPercentLeft", true);
            j0.p("marginAuto", true);
            j0.p("padding", true);
            j0.p("paddingTop", true);
            j0.p("paddingRight", true);
            j0.p("paddingBottom", true);
            j0.p("paddingLeft", true);
            j0.p("paddingPercent", true);
            j0.p("paddingPercentTop", true);
            j0.p("paddingPercentRight", true);
            j0.p("paddingPercentBottom", true);
            j0.p("paddingPercentLeft", true);
            j0.p("border", true);
            j0.p("borderTop", true);
            j0.p("borderRight", true);
            j0.p("borderBottom", true);
            j0.p("borderLeft", true);
            j0.p("gap", true);
            j0.p("gapColumn", true);
            j0.p("gapRow", true);
            j0.p("gapPercent", true);
            j0.p("gapPercentColumn", true);
            j0.p("gapPercentRow", true);
            j0.p("boxSizing", true);
            j0.p("width", true);
            j0.p("widthPercent", true);
            j0.p("widthAuto", true);
            j0.p("height", true);
            j0.p("heightPercent", true);
            j0.p("heightAuto", true);
            j0.p("minWidth", true);
            j0.p("minWidthPercent", true);
            j0.p("minHeight", true);
            j0.p("minHeightPercent", true);
            j0.p("maxWidth", true);
            j0.p("maxWidthPercent", true);
            j0.p("maxHeight", true);
            j0.p("maxHeightPercent", true);
            j0.p("aspectRatio", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final UniversalLayoutDataDto deserialize(Decoder decoder) throws UnknownFieldException {
            String str;
            String str2;
            String str3;
            String str4;
            Boolean bool;
            Float f;
            Float f2;
            Float f3;
            String str5;
            Float f4;
            Float f5;
            Float f6;
            String str6;
            String str7;
            String str8;
            String str9;
            String str10;
            UniversalContentDataDto universalContentDataDto;
            UniversalStyleDataDto universalStyleDataDto;
            List list;
            String str11;
            int i;
            String str12;
            String str13;
            String str14;
            String str15;
            String str16;
            Float f7;
            String str17;
            Float f8;
            Boolean bool2;
            List list2;
            Float f9;
            Float f10;
            Float f11;
            Float f12;
            List list3;
            Float f13;
            Float f14;
            Float f15;
            Float f16;
            String str18;
            Float f17;
            List list4;
            Float f18;
            Float f19;
            Float f20;
            List list5;
            Float f21;
            Float f22;
            Float f23;
            Float f24;
            String str19;
            List list6;
            Float f25;
            Float f26;
            Float f27;
            Float f28;
            Float f29;
            List list7;
            Float f30;
            Float f31;
            Float f32;
            Float f33;
            List list8;
            Float f34;
            Float f35;
            Float f36;
            Float f37;
            List list9;
            Float f38;
            Float f39;
            List list10;
            Float f40;
            Float f41;
            String str20;
            String str21;
            Float f42;
            Boolean bool3;
            String str22;
            Float f43;
            int i2;
            int i3;
            Float f44;
            String str23;
            int i4;
            String str24;
            String str25;
            List list11;
            String str26;
            String str27;
            String str28;
            String str29;
            String str30;
            String str31;
            String str32;
            String str33;
            int i5;
            Float f45;
            Float f46;
            int i6;
            Float f47;
            Float f48;
            int i7;
            UniversalContentDataDto universalContentDataDto2;
            String str34;
            int i8;
            UniversalStyleDataDto universalStyleDataDto2;
            String str35;
            String str36;
            String str37;
            String str38;
            Float f49;
            Float f50;
            String str39;
            Float f51;
            int i9;
            Float f52;
            Float f53;
            String str40;
            String str41;
            Float f54;
            Float f55;
            Float f56;
            Float f57;
            String str42;
            Float f58;
            Float f59;
            Float f60;
            Float f61;
            Float f62;
            int i10;
            Float f63;
            Float f64;
            Float f65;
            Float f66;
            int i11;
            Float f67;
            Float f68;
            String str43;
            int i12;
            String str44;
            int i13;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str45 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str46 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                UniversalContentDataDto universalContentDataDto3 = (UniversalContentDataDto) cVarB.y(serialDescriptor, 2, i.c, (Object) null);
                UniversalStyleDataDto universalStyleDataDto3 = (UniversalStyleDataDto) cVarB.y(serialDescriptor, 3, s.c, (Object) null);
                List list12 = (List) cVarB.y(serialDescriptor, 4, new f(a), (Object) null);
                String str47 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                String str48 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                String str49 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                String str50 = (String) cVarB.y(serialDescriptor, 8, y0, (Object) null);
                String str51 = (String) cVarB.y(serialDescriptor, 9, y0, (Object) null);
                String str52 = (String) cVarB.y(serialDescriptor, 10, y0, (Object) null);
                String str53 = (String) cVarB.y(serialDescriptor, 11, y0, (Object) null);
                String str54 = (String) cVarB.y(serialDescriptor, 12, y0, (Object) null);
                String str55 = (String) cVarB.y(serialDescriptor, 13, y0, (Object) null);
                String str56 = (String) cVarB.y(serialDescriptor, 14, y0, (Object) null);
                n nVar = n.e;
                Float f69 = (Float) cVarB.y(serialDescriptor, 15, nVar, (Object) null);
                Float f70 = (Float) cVarB.y(serialDescriptor, 16, nVar, (Object) null);
                Float f71 = (Float) cVarB.y(serialDescriptor, 17, nVar, (Object) null);
                String str57 = (String) cVarB.y(serialDescriptor, 18, y0, (Object) null);
                Float f72 = (Float) cVarB.y(serialDescriptor, 19, nVar, (Object) null);
                xn.f fVar = xn.f.e;
                Boolean bool4 = (Boolean) cVarB.y(serialDescriptor, 20, fVar, (Object) null);
                k kVar = k.d;
                List list13 = (List) cVarB.y(serialDescriptor, 21, kVar, (Object) null);
                Float f73 = (Float) cVarB.y(serialDescriptor, 22, nVar, (Object) null);
                Float f74 = (Float) cVarB.y(serialDescriptor, 23, nVar, (Object) null);
                Float f75 = (Float) cVarB.y(serialDescriptor, 24, nVar, (Object) null);
                Float f76 = (Float) cVarB.y(serialDescriptor, 25, nVar, (Object) null);
                List list14 = (List) cVarB.y(serialDescriptor, 26, kVar, (Object) null);
                Float f77 = (Float) cVarB.y(serialDescriptor, 27, nVar, (Object) null);
                Float f78 = (Float) cVarB.y(serialDescriptor, 28, nVar, (Object) null);
                Float f79 = (Float) cVarB.y(serialDescriptor, 29, nVar, (Object) null);
                Float f80 = (Float) cVarB.y(serialDescriptor, 30, nVar, (Object) null);
                String str58 = (String) cVarB.y(serialDescriptor, 31, y0, (Object) null);
                List list15 = (List) cVarB.y(serialDescriptor, 32, kVar, (Object) null);
                Float f81 = (Float) cVarB.y(serialDescriptor, 33, nVar, (Object) null);
                Float f82 = (Float) cVarB.y(serialDescriptor, 34, nVar, (Object) null);
                Float f83 = (Float) cVarB.y(serialDescriptor, 35, nVar, (Object) null);
                Float f84 = (Float) cVarB.y(serialDescriptor, 36, nVar, (Object) null);
                List list16 = (List) cVarB.y(serialDescriptor, 37, kVar, (Object) null);
                Float f85 = (Float) cVarB.y(serialDescriptor, 38, nVar, (Object) null);
                Float f86 = (Float) cVarB.y(serialDescriptor, 39, nVar, (Object) null);
                Float f87 = (Float) cVarB.y(serialDescriptor, 40, nVar, (Object) null);
                Float f88 = (Float) cVarB.y(serialDescriptor, 41, nVar, (Object) null);
                String str59 = (String) cVarB.y(serialDescriptor, 42, y0, (Object) null);
                List list17 = (List) cVarB.y(serialDescriptor, 43, kVar, (Object) null);
                Float f89 = (Float) cVarB.y(serialDescriptor, 44, nVar, (Object) null);
                Float f91 = (Float) cVarB.y(serialDescriptor, 45, nVar, (Object) null);
                Float f92 = (Float) cVarB.y(serialDescriptor, 46, nVar, (Object) null);
                Float f93 = (Float) cVarB.y(serialDescriptor, 47, nVar, (Object) null);
                List list18 = (List) cVarB.y(serialDescriptor, 48, kVar, (Object) null);
                Float f94 = (Float) cVarB.y(serialDescriptor, 49, nVar, (Object) null);
                Float f95 = (Float) cVarB.y(serialDescriptor, 50, nVar, (Object) null);
                Float f96 = (Float) cVarB.y(serialDescriptor, 51, nVar, (Object) null);
                Float f97 = (Float) cVarB.y(serialDescriptor, 52, nVar, (Object) null);
                List list19 = (List) cVarB.y(serialDescriptor, 53, kVar, (Object) null);
                Float f98 = (Float) cVarB.y(serialDescriptor, 54, nVar, (Object) null);
                Float f99 = (Float) cVarB.y(serialDescriptor, 55, nVar, (Object) null);
                Float f100 = (Float) cVarB.y(serialDescriptor, 56, nVar, (Object) null);
                Float f101 = (Float) cVarB.y(serialDescriptor, 57, nVar, (Object) null);
                List list20 = (List) cVarB.y(serialDescriptor, 58, kVar, (Object) null);
                Float f102 = (Float) cVarB.y(serialDescriptor, 59, nVar, (Object) null);
                Float f103 = (Float) cVarB.y(serialDescriptor, 60, nVar, (Object) null);
                List list21 = (List) cVarB.y(serialDescriptor, 61, kVar, (Object) null);
                Float f104 = (Float) cVarB.y(serialDescriptor, 62, nVar, (Object) null);
                Float f105 = (Float) cVarB.y(serialDescriptor, 63, nVar, (Object) null);
                String str60 = (String) cVarB.y(serialDescriptor, 64, y0, (Object) null);
                String str61 = (String) cVarB.y(serialDescriptor, 65, y0, (Object) null);
                Float f106 = (Float) cVarB.y(serialDescriptor, 66, nVar, (Object) null);
                Boolean bool5 = (Boolean) cVarB.y(serialDescriptor, 67, fVar, (Object) null);
                String str62 = (String) cVarB.y(serialDescriptor, 68, y0, (Object) null);
                Float f107 = (Float) cVarB.y(serialDescriptor, 69, nVar, (Object) null);
                Boolean bool6 = (Boolean) cVarB.y(serialDescriptor, 70, fVar, (Object) null);
                String str63 = (String) cVarB.y(serialDescriptor, 71, y0, (Object) null);
                Float f108 = (Float) cVarB.y(serialDescriptor, 72, nVar, (Object) null);
                String str64 = (String) cVarB.y(serialDescriptor, 73, y0, (Object) null);
                Float f109 = (Float) cVarB.y(serialDescriptor, 74, nVar, (Object) null);
                String str65 = (String) cVarB.y(serialDescriptor, 75, y0, (Object) null);
                Float f110 = (Float) cVarB.y(serialDescriptor, 76, nVar, (Object) null);
                String str66 = (String) cVarB.y(serialDescriptor, 77, y0, (Object) null);
                Float f111 = (Float) cVarB.y(serialDescriptor, 78, nVar, (Object) null);
                str21 = str60;
                list4 = list15;
                f3 = (Float) cVarB.y(serialDescriptor, 79, nVar, (Object) null);
                i3 = 65535;
                str4 = str63;
                i = -1;
                i2 = -1;
                f40 = f104;
                list = list12;
                str15 = str51;
                f4 = f111;
                str2 = str49;
                str11 = str48;
                str14 = str47;
                str12 = str50;
                str13 = str52;
                str9 = str53;
                f6 = f70;
                f2 = f69;
                str16 = str56;
                str7 = str55;
                str8 = str54;
                universalContentDataDto = universalContentDataDto3;
                str10 = str46;
                f7 = f71;
                str17 = str57;
                f8 = f72;
                str = str45;
                bool2 = bool4;
                universalStyleDataDto = universalStyleDataDto3;
                list2 = list13;
                f9 = f73;
                f10 = f74;
                f11 = f75;
                f12 = f76;
                list3 = list14;
                f13 = f77;
                f14 = f78;
                f15 = f79;
                f16 = f80;
                str18 = str58;
                f17 = f81;
                f18 = f82;
                f19 = f83;
                f20 = f84;
                list5 = list16;
                f21 = f85;
                f22 = f86;
                f23 = f87;
                f24 = f88;
                str19 = str59;
                list6 = list17;
                f25 = f89;
                f26 = f91;
                f27 = f92;
                f29 = f93;
                list7 = list18;
                f30 = f94;
                f31 = f95;
                f32 = f96;
                f33 = f97;
                list8 = list19;
                f34 = f98;
                f35 = f99;
                f36 = f100;
                f37 = f101;
                list9 = list20;
                f38 = f102;
                f39 = f103;
                list10 = list21;
                f41 = f105;
                str20 = str61;
                f42 = f106;
                bool3 = bool5;
                str22 = str62;
                f5 = f107;
                bool = bool6;
                f = f108;
                str6 = str64;
                f28 = f109;
                str3 = str65;
                f43 = f110;
                str5 = str66;
            } else {
                int i14 = 2;
                int i15 = 1;
                boolean z = true;
                int i16 = 0;
                int i17 = 0;
                Float f112 = null;
                Float f113 = null;
                String str67 = null;
                String str68 = null;
                Boolean bool7 = null;
                Float f114 = null;
                String str69 = null;
                Boolean bool8 = null;
                Float f115 = null;
                String str70 = null;
                String str71 = null;
                String str72 = null;
                UniversalContentDataDto universalContentDataDto4 = null;
                UniversalStyleDataDto universalStyleDataDto4 = null;
                List list22 = null;
                String str73 = null;
                String str74 = null;
                String str75 = null;
                String str76 = null;
                String str77 = null;
                String str78 = null;
                String str79 = null;
                String str80 = null;
                String str81 = null;
                String str82 = null;
                Float f116 = null;
                Float f117 = null;
                Float f118 = null;
                String str83 = null;
                Float f119 = null;
                Boolean bool9 = null;
                List list23 = null;
                Float f120 = null;
                Float f121 = null;
                Float f122 = null;
                Float f123 = null;
                List list24 = null;
                Float f124 = null;
                Float f125 = null;
                Float f126 = null;
                Float f127 = null;
                String str84 = null;
                List list25 = null;
                Float f128 = null;
                Float f129 = null;
                Float f130 = null;
                Float f131 = null;
                List list26 = null;
                Float f132 = null;
                Float f133 = null;
                Float f134 = null;
                Float f135 = null;
                String str85 = null;
                List list27 = null;
                Float f136 = null;
                Float f137 = null;
                Float f138 = null;
                Float f139 = null;
                List list28 = null;
                Float f140 = null;
                Float f141 = null;
                Float f142 = null;
                Float f143 = null;
                List list29 = null;
                Float f144 = null;
                Float f145 = null;
                Float f146 = null;
                Float f147 = null;
                List list30 = null;
                Float f148 = null;
                Float f149 = null;
                List list31 = null;
                Float f150 = null;
                Float f151 = null;
                String str86 = null;
                String str87 = null;
                Float f152 = null;
                int i18 = 4;
                int i19 = 8;
                int i20 = 0;
                String str88 = null;
                Float f153 = null;
                Float f154 = null;
                while (z) {
                    Boolean bool10 = bool8;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            f44 = f112;
                            str23 = str88;
                            i4 = i20;
                            str24 = str69;
                            str25 = str72;
                            list11 = list22;
                            str26 = str73;
                            str27 = str74;
                            str28 = str76;
                            str29 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str33 = str81;
                            i5 = i16;
                            f45 = f116;
                            f46 = f117;
                            i6 = i17;
                            f47 = f138;
                            f48 = f113;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str34 = str75;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            Unit unit = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            z = false;
                            str88 = str23;
                            f112 = f44;
                            str35 = str34;
                            f117 = f46;
                            str36 = str26;
                            f113 = f48;
                            list22 = list11;
                            f138 = f47;
                            i17 = i6;
                            str37 = str33;
                            str38 = str29;
                            str69 = str24;
                            str76 = str28;
                            f49 = f45;
                            bool8 = bool10;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 0:
                            f44 = f112;
                            str23 = str88;
                            i4 = i20;
                            str24 = str69;
                            int i21 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            list11 = list22;
                            str26 = str73;
                            str27 = str74;
                            str28 = str76;
                            str29 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str33 = str81;
                            f45 = f116;
                            f46 = f117;
                            i6 = i17;
                            f47 = f138;
                            f48 = f113;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str34 = str75;
                            str25 = str72;
                            i7 = i21;
                            String str89 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str71);
                            Unit unit2 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            str71 = str89;
                            i5 = i16 | 1;
                            str88 = str23;
                            f112 = f44;
                            str35 = str34;
                            f117 = f46;
                            str36 = str26;
                            f113 = f48;
                            list22 = list11;
                            f138 = f47;
                            i17 = i6;
                            str37 = str33;
                            str38 = str29;
                            str69 = str24;
                            str76 = str28;
                            f49 = f45;
                            bool8 = bool10;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 1:
                            Float f155 = f112;
                            i4 = i20;
                            str24 = str69;
                            int i22 = i14;
                            UniversalContentDataDto universalContentDataDto5 = universalContentDataDto4;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            list11 = list22;
                            str26 = str73;
                            str27 = str74;
                            str28 = str76;
                            str29 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str33 = str81;
                            f45 = f116;
                            f46 = f117;
                            i6 = i17;
                            f47 = f138;
                            f48 = f113;
                            str34 = str75;
                            i8 = i22;
                            int i23 = i15;
                            universalContentDataDto2 = universalContentDataDto5;
                            String str90 = (String) cVarB.y(serialDescriptor, i23, Y0.a, str72);
                            Unit unit3 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            str25 = str90;
                            i5 = i16 | 2;
                            i7 = i23;
                            str88 = str88;
                            f112 = f155;
                            str35 = str34;
                            f117 = f46;
                            str36 = str26;
                            f113 = f48;
                            list22 = list11;
                            f138 = f47;
                            i17 = i6;
                            str37 = str33;
                            str38 = str29;
                            str69 = str24;
                            str76 = str28;
                            f49 = f45;
                            bool8 = bool10;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 2:
                            Float f156 = f112;
                            i4 = i20;
                            str24 = str69;
                            str27 = str74;
                            str28 = str76;
                            str29 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str33 = str81;
                            f45 = f116;
                            i6 = i17;
                            int i24 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            UniversalContentDataDto universalContentDataDto6 = (UniversalContentDataDto) cVarB.y(serialDescriptor, i24, i.c, universalContentDataDto4);
                            i18 = 4;
                            Unit unit4 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 4;
                            i8 = i24;
                            str88 = str88;
                            str25 = str72;
                            str35 = str75;
                            f117 = f117;
                            i7 = i15;
                            str36 = str73;
                            f113 = f113;
                            universalContentDataDto2 = universalContentDataDto6;
                            list22 = list22;
                            f138 = f138;
                            f112 = f156;
                            i17 = i6;
                            str37 = str33;
                            str38 = str29;
                            str69 = str24;
                            str76 = str28;
                            f49 = f45;
                            bool8 = bool10;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 3:
                            Float f157 = f112;
                            i4 = i20;
                            String str91 = str69;
                            str27 = str74;
                            str28 = str76;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            f45 = f116;
                            int i25 = i17;
                            UniversalStyleDataDto universalStyleDataDto5 = (UniversalStyleDataDto) cVarB.y(serialDescriptor, 3, s.c, universalStyleDataDto4);
                            i19 = 8;
                            Unit unit5 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 8;
                            str88 = str88;
                            str25 = str72;
                            i18 = 4;
                            str35 = str75;
                            f117 = f117;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f113 = f113;
                            i8 = i14;
                            list22 = list22;
                            f138 = f138;
                            universalStyleDataDto2 = universalStyleDataDto5;
                            i17 = i25;
                            str37 = str81;
                            str38 = str77;
                            str69 = str91;
                            f112 = f157;
                            str76 = str28;
                            f49 = f45;
                            bool8 = bool10;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 4:
                            f50 = f112;
                            i4 = i20;
                            str39 = str69;
                            str27 = str74;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            f51 = f116;
                            i9 = i17;
                            f52 = f138;
                            List list32 = (List) cVarB.y(serialDescriptor, i18, new f(a), list22);
                            Unit unit6 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 16;
                            str88 = str88;
                            str37 = str81;
                            str25 = str72;
                            str38 = str77;
                            i18 = 4;
                            i19 = 8;
                            str35 = str75;
                            f117 = f117;
                            i7 = i15;
                            str76 = str76;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f113 = f113;
                            list22 = list32;
                            f49 = f51;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            f138 = f52;
                            bool8 = bool10;
                            f112 = f50;
                            i17 = i9;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 5:
                            f50 = f112;
                            i4 = i20;
                            str39 = str69;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            f51 = f116;
                            i9 = i17;
                            f52 = f138;
                            str27 = str74;
                            String str92 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str73);
                            i5 = i16 | 32;
                            Unit unit7 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            str88 = str88;
                            str37 = str81;
                            str25 = str72;
                            str38 = str77;
                            i19 = 8;
                            str35 = str75;
                            f117 = f117;
                            i7 = i15;
                            str76 = str76;
                            universalContentDataDto2 = universalContentDataDto4;
                            f113 = f113;
                            str36 = str92;
                            f49 = f51;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            f138 = f52;
                            bool8 = bool10;
                            f112 = f50;
                            i17 = i9;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 6:
                            f53 = f112;
                            i4 = i20;
                            str39 = str69;
                            str40 = str76;
                            str41 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            f54 = f116;
                            f55 = f117;
                            i9 = i17;
                            f56 = f138;
                            f57 = f113;
                            str42 = str75;
                            String str93 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str74);
                            i5 = i16 | 64;
                            Unit unit8 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            str27 = str93;
                            str88 = str88;
                            str37 = str81;
                            str25 = str72;
                            str38 = str41;
                            f112 = f53;
                            i19 = 8;
                            str35 = str42;
                            f117 = f55;
                            i7 = i15;
                            str76 = str40;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f113 = f57;
                            f49 = f54;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            f138 = f56;
                            bool8 = bool10;
                            i17 = i9;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 7:
                            f53 = f112;
                            String str94 = str88;
                            i4 = i20;
                            str39 = str69;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            f54 = f116;
                            f55 = f117;
                            i9 = i17;
                            f56 = f138;
                            f57 = f113;
                            String str95 = str76;
                            str41 = str77;
                            str40 = str95;
                            str42 = (String) cVarB.y(serialDescriptor, 7, Y0.a, str75);
                            int i26 = i16 | EnumC2825b.GCM_TAG_BITS_LENGTH;
                            Unit unit9 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i26;
                            str88 = str94;
                            str37 = str81;
                            str25 = str72;
                            str27 = str74;
                            str38 = str41;
                            f112 = f53;
                            i19 = 8;
                            str35 = str42;
                            f117 = f55;
                            i7 = i15;
                            str76 = str40;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f113 = f57;
                            f49 = f54;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            f138 = f56;
                            bool8 = bool10;
                            i17 = i9;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 8:
                            String str96 = str88;
                            i4 = i20;
                            str39 = str69;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            f58 = f117;
                            i9 = i17;
                            f59 = f138;
                            f60 = f113;
                            String str97 = (String) cVarB.y(serialDescriptor, i19, Y0.a, str76);
                            Unit unit10 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 256;
                            f49 = f116;
                            str88 = str96;
                            str37 = str81;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            bool8 = bool10;
                            f112 = f112;
                            i19 = 8;
                            str76 = str97;
                            f117 = f58;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f113 = f60;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            f138 = f59;
                            i17 = i9;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 9:
                            String str98 = str88;
                            i4 = i20;
                            str39 = str69;
                            str31 = str79;
                            str32 = str80;
                            f58 = f117;
                            i9 = i17;
                            f59 = f138;
                            f60 = f113;
                            str30 = str78;
                            String str99 = (String) cVarB.y(serialDescriptor, 9, Y0.a, str77);
                            Unit unit11 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 512;
                            f49 = f116;
                            str88 = str98;
                            str37 = str81;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            bool8 = bool10;
                            f112 = f112;
                            str38 = str99;
                            f117 = f58;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f113 = f60;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            f138 = f59;
                            i17 = i9;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 10:
                            f61 = f112;
                            String str100 = str88;
                            i4 = i20;
                            str39 = str69;
                            str32 = str80;
                            f62 = f117;
                            i10 = i17;
                            f63 = f138;
                            f64 = f113;
                            str31 = str79;
                            String str101 = (String) cVarB.y(serialDescriptor, 10, Y0.a, str78);
                            Unit unit12 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 1024;
                            str30 = str101;
                            f49 = f116;
                            str88 = str100;
                            str37 = str81;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            f113 = f64;
                            bool8 = bool10;
                            f112 = f61;
                            f117 = f62;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            f61 = f112;
                            String str102 = str88;
                            i4 = i20;
                            str39 = str69;
                            f62 = f117;
                            i10 = i17;
                            f63 = f138;
                            f64 = f113;
                            str32 = str80;
                            String str103 = (String) cVarB.y(serialDescriptor, 11, Y0.a, str79);
                            Unit unit13 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 2048;
                            str31 = str103;
                            f49 = f116;
                            str88 = str102;
                            str37 = str81;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            f113 = f64;
                            bool8 = bool10;
                            f112 = f61;
                            f117 = f62;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            f61 = f112;
                            String str104 = str88;
                            i4 = i20;
                            str39 = str69;
                            f62 = f117;
                            i10 = i17;
                            f63 = f138;
                            f64 = f113;
                            String str105 = (String) cVarB.y(serialDescriptor, 12, Y0.a, str80);
                            Unit unit14 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 4096;
                            str32 = str105;
                            f49 = f116;
                            str88 = str104;
                            str37 = str81;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            f113 = f64;
                            bool8 = bool10;
                            f112 = f61;
                            f117 = f62;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            f61 = f112;
                            String str106 = str88;
                            str39 = str69;
                            f62 = f117;
                            i10 = i17;
                            f63 = f138;
                            f64 = f113;
                            i4 = i20;
                            String str107 = (String) cVarB.y(serialDescriptor, 13, Y0.a, str81);
                            Unit unit15 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 8192;
                            str37 = str107;
                            f49 = f116;
                            str88 = str106;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            f113 = f64;
                            bool8 = bool10;
                            f112 = f61;
                            f117 = f62;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            f61 = f112;
                            str39 = str69;
                            f62 = f117;
                            i10 = i17;
                            f63 = f138;
                            f64 = f113;
                            String str108 = (String) cVarB.y(serialDescriptor, 14, Y0.a, str82);
                            int i27 = i16 | Op.c.DELETED_ALL_CHAT_TYPE;
                            Unit unit16 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            str82 = str108;
                            i5 = i27;
                            i4 = i20;
                            f49 = f116;
                            str88 = str88;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f113 = f64;
                            bool8 = bool10;
                            f112 = f61;
                            f117 = f62;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 15:
                            f61 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f64 = f113;
                            f62 = f117;
                            Float f158 = (Float) cVarB.y(serialDescriptor, 15, n.e, f116);
                            int i28 = i16 | Op.c.OPENLINK_ILLEGAL_BLIND;
                            Unit unit17 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f49 = f158;
                            i4 = i20;
                            i5 = i28;
                            str25 = str72;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f113 = f64;
                            bool8 = bool10;
                            f112 = f61;
                            f117 = f62;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            str36 = str73;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 16:
                            Float f159 = f112;
                            str39 = str69;
                            i10 = i17;
                            Float f160 = (Float) cVarB.y(serialDescriptor, 16, n.e, f117);
                            Unit unit18 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            i5 = i16 | 65536;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f118 = f118;
                            f113 = f113;
                            bool8 = bool10;
                            f117 = f160;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f138;
                            f112 = f159;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 17:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f161 = (Float) cVarB.y(serialDescriptor, 17, n.e, f118);
                            i11 = i16 | 131072;
                            Unit unit19 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f118 = f161;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 18:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            String str109 = (String) cVarB.y(serialDescriptor, 18, Y0.a, str83);
                            i11 = i16 | 262144;
                            Unit unit20 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            str83 = str109;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 19:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f162 = (Float) cVarB.y(serialDescriptor, 19, n.e, f119);
                            i11 = i16 | 524288;
                            Unit unit21 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f119 = f162;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 20:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Boolean bool11 = (Boolean) cVarB.y(serialDescriptor, 20, xn.f.e, bool9);
                            i11 = i16 | 1048576;
                            Unit unit22 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            bool9 = bool11;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 21:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            List list33 = (List) cVarB.y(serialDescriptor, 21, k.d, list23);
                            i11 = i16 | 2097152;
                            Unit unit23 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            list23 = list33;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 22:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f163 = (Float) cVarB.y(serialDescriptor, 22, n.e, f120);
                            i11 = i16 | 4194304;
                            Unit unit24 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f120 = f163;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 23:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f164 = (Float) cVarB.y(serialDescriptor, 23, n.e, f121);
                            i11 = i16 | 8388608;
                            Unit unit25 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f121 = f164;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 24:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f165 = (Float) cVarB.y(serialDescriptor, 24, n.e, f122);
                            i11 = i16 | 16777216;
                            Unit unit26 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f122 = f165;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 25:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f166 = (Float) cVarB.y(serialDescriptor, 25, n.e, f123);
                            i11 = i16 | 33554432;
                            Unit unit27 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f123 = f166;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 26:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            List list34 = (List) cVarB.y(serialDescriptor, 26, k.d, list24);
                            i11 = i16 | 67108864;
                            Unit unit28 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            list24 = list34;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 27:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f167 = (Float) cVarB.y(serialDescriptor, 27, n.e, f124);
                            i11 = i16 | 134217728;
                            Unit unit29 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f124 = f167;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 28:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f168 = (Float) cVarB.y(serialDescriptor, 28, n.e, f125);
                            i11 = i16 | Op.c.SECRET_CHAT_TYPE;
                            Unit unit30 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f125 = f168;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 29:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f169 = (Float) cVarB.y(serialDescriptor, 29, n.e, f126);
                            i11 = i16 | 536870912;
                            Unit unit31 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f126 = f169;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 30:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            Float f170 = (Float) cVarB.y(serialDescriptor, 30, n.e, f127);
                            i11 = i16 | 1073741824;
                            Unit unit32 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            f127 = f170;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 31:
                            f65 = f112;
                            str39 = str69;
                            i10 = i17;
                            f63 = f138;
                            f66 = f113;
                            String str110 = (String) cVarB.y(serialDescriptor, 31, Y0.a, str84);
                            i11 = i16 | Integer.MIN_VALUE;
                            Unit unit33 = Unit.a;
                            f128 = f128;
                            list25 = list25;
                            str87 = str87;
                            str86 = str86;
                            str84 = str110;
                            i5 = i11;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            f49 = f116;
                            f113 = f66;
                            bool8 = bool10;
                            f112 = f65;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f138 = f63;
                            i17 = i10;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str69 = str39;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 32:
                            f67 = f112;
                            String str111 = str69;
                            int i29 = i17;
                            Float f171 = f138;
                            Float f172 = f113;
                            List list35 = (List) cVarB.y(serialDescriptor, 32, k.d, list25);
                            int i30 = i29 | 1;
                            Unit unit34 = Unit.a;
                            i17 = i30;
                            f113 = f172;
                            f138 = f171;
                            str87 = str87;
                            str86 = str86;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            f128 = f128;
                            bool8 = bool10;
                            str69 = str111;
                            list25 = list35;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f112 = f67;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 33:
                            f68 = f112;
                            str43 = str69;
                            int i31 = i17;
                            Float f173 = f138;
                            Float f174 = f113;
                            Float f175 = (Float) cVarB.y(serialDescriptor, 33, n.e, f128);
                            int i32 = i31 | 2;
                            Unit unit35 = Unit.a;
                            i17 = i32;
                            f113 = f174;
                            f138 = f173;
                            str87 = str87;
                            str86 = str86;
                            f128 = f175;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 34:
                            f68 = f112;
                            str43 = str69;
                            int i33 = i17;
                            Float f176 = f138;
                            Float f177 = f113;
                            Float f178 = (Float) cVarB.y(serialDescriptor, 34, n.e, f129);
                            int i34 = i33 | 4;
                            Unit unit36 = Unit.a;
                            i17 = i34;
                            f113 = f177;
                            f138 = f176;
                            str87 = str87;
                            str86 = str86;
                            f129 = f178;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 35:
                            f68 = f112;
                            str43 = str69;
                            int i35 = i17;
                            Float f179 = f138;
                            Float f180 = f113;
                            Float f181 = (Float) cVarB.y(serialDescriptor, 35, n.e, f130);
                            int i36 = i35 | 8;
                            Unit unit37 = Unit.a;
                            i17 = i36;
                            f113 = f180;
                            f138 = f179;
                            str87 = str87;
                            str86 = str86;
                            f130 = f181;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 36:
                            f68 = f112;
                            str43 = str69;
                            int i37 = i17;
                            Float f182 = f138;
                            Float f183 = f113;
                            Float f184 = (Float) cVarB.y(serialDescriptor, 36, n.e, f131);
                            int i38 = i37 | 16;
                            Unit unit38 = Unit.a;
                            i17 = i38;
                            f113 = f183;
                            f138 = f182;
                            str87 = str87;
                            str86 = str86;
                            f131 = f184;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 37:
                            f68 = f112;
                            str43 = str69;
                            int i39 = i17;
                            Float f185 = f138;
                            Float f186 = f113;
                            List list36 = (List) cVarB.y(serialDescriptor, 37, k.d, list26);
                            int i40 = i39 | 32;
                            Unit unit39 = Unit.a;
                            i17 = i40;
                            f113 = f186;
                            f138 = f185;
                            str87 = str87;
                            str86 = str86;
                            list26 = list36;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 38:
                            f68 = f112;
                            str43 = str69;
                            int i41 = i17;
                            Float f187 = f138;
                            Float f188 = f113;
                            Float f189 = (Float) cVarB.y(serialDescriptor, 38, n.e, f132);
                            int i42 = i41 | 64;
                            Unit unit40 = Unit.a;
                            i17 = i42;
                            f113 = f188;
                            f138 = f187;
                            str87 = str87;
                            str86 = str86;
                            f132 = f189;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 39:
                            f68 = f112;
                            str43 = str69;
                            int i43 = i17;
                            Float f190 = f138;
                            Float f191 = f113;
                            Float f192 = (Float) cVarB.y(serialDescriptor, 39, n.e, f133);
                            int i44 = i43 | EnumC2825b.GCM_TAG_BITS_LENGTH;
                            Unit unit41 = Unit.a;
                            i17 = i44;
                            f113 = f191;
                            f138 = f190;
                            str87 = str87;
                            str86 = str86;
                            f133 = f192;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 40:
                            f68 = f112;
                            str43 = str69;
                            int i45 = i17;
                            Float f193 = f138;
                            Float f194 = f113;
                            Float f195 = (Float) cVarB.y(serialDescriptor, 40, n.e, f134);
                            int i46 = i45 | 256;
                            Unit unit42 = Unit.a;
                            i17 = i46;
                            f113 = f194;
                            f138 = f193;
                            str87 = str87;
                            str86 = str86;
                            f134 = f195;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 41:
                            f68 = f112;
                            str43 = str69;
                            int i47 = i17;
                            Float f196 = f138;
                            Float f197 = f113;
                            Float f198 = (Float) cVarB.y(serialDescriptor, 41, n.e, f135);
                            int i48 = i47 | 512;
                            Unit unit43 = Unit.a;
                            i17 = i48;
                            f113 = f197;
                            f138 = f196;
                            str87 = str87;
                            str86 = str86;
                            f135 = f198;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 42:
                            f68 = f112;
                            str43 = str69;
                            int i49 = i17;
                            Float f199 = f138;
                            Float f200 = f113;
                            String str112 = (String) cVarB.y(serialDescriptor, 42, Y0.a, str85);
                            int i50 = i49 | 1024;
                            Unit unit44 = Unit.a;
                            i17 = i50;
                            f113 = f200;
                            f138 = f199;
                            str87 = str87;
                            str86 = str86;
                            str85 = str112;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 43:
                            f68 = f112;
                            str43 = str69;
                            int i51 = i17;
                            Float f201 = f138;
                            Float f202 = f113;
                            List list37 = (List) cVarB.y(serialDescriptor, 43, k.d, list27);
                            int i52 = i51 | 2048;
                            Unit unit45 = Unit.a;
                            i17 = i52;
                            f113 = f202;
                            f138 = f201;
                            str87 = str87;
                            str86 = str86;
                            list27 = list37;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 44:
                            f68 = f112;
                            str43 = str69;
                            int i53 = i17;
                            Float f203 = f138;
                            Float f204 = f113;
                            Float f205 = (Float) cVarB.y(serialDescriptor, 44, n.e, f136);
                            int i54 = i53 | 4096;
                            Unit unit46 = Unit.a;
                            i17 = i54;
                            f113 = f204;
                            f138 = f203;
                            str87 = str87;
                            str86 = str86;
                            f136 = f205;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 45:
                            f68 = f112;
                            str43 = str69;
                            Float f206 = f138;
                            Float f207 = (Float) cVarB.y(serialDescriptor, 45, n.e, f137);
                            Unit unit47 = Unit.a;
                            i17 |= 8192;
                            f113 = f113;
                            f138 = f206;
                            str87 = str87;
                            str86 = str86;
                            f137 = f207;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 46:
                            f68 = f112;
                            str43 = str69;
                            Float f208 = (Float) cVarB.y(serialDescriptor, 46, n.e, f138);
                            i12 = i17 | Op.c.DELETED_ALL_CHAT_TYPE;
                            Unit unit48 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f138 = f208;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 47:
                            f68 = f112;
                            str43 = str69;
                            Float f209 = (Float) cVarB.y(serialDescriptor, 47, n.e, f139);
                            i12 = i17 | Op.c.OPENLINK_ILLEGAL_BLIND;
                            Unit unit49 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f139 = f209;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 48:
                            f68 = f112;
                            str43 = str69;
                            List list38 = (List) cVarB.y(serialDescriptor, 48, k.d, list28);
                            i12 = i17 | 65536;
                            Unit unit50 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            list28 = list38;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 49:
                            f68 = f112;
                            str43 = str69;
                            Float f210 = (Float) cVarB.y(serialDescriptor, 49, n.e, f140);
                            i12 = i17 | 131072;
                            Unit unit51 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f140 = f210;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 50:
                            f68 = f112;
                            str43 = str69;
                            Float f211 = (Float) cVarB.y(serialDescriptor, 50, n.e, f141);
                            i12 = i17 | 262144;
                            Unit unit52 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f141 = f211;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 51:
                            f68 = f112;
                            str43 = str69;
                            Float f212 = (Float) cVarB.y(serialDescriptor, 51, n.e, f142);
                            i12 = i17 | 524288;
                            Unit unit53 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f142 = f212;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 52:
                            f68 = f112;
                            str43 = str69;
                            Float f213 = (Float) cVarB.y(serialDescriptor, 52, n.e, f143);
                            i12 = i17 | 1048576;
                            Unit unit54 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f143 = f213;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 53:
                            f68 = f112;
                            str43 = str69;
                            List list39 = (List) cVarB.y(serialDescriptor, 53, k.d, list29);
                            i12 = i17 | 2097152;
                            Unit unit55 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            list29 = list39;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 54:
                            f68 = f112;
                            str43 = str69;
                            Float f214 = (Float) cVarB.y(serialDescriptor, 54, n.e, f144);
                            i12 = i17 | 4194304;
                            Unit unit56 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f144 = f214;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 55:
                            f68 = f112;
                            str43 = str69;
                            Float f215 = (Float) cVarB.y(serialDescriptor, 55, n.e, f145);
                            i12 = i17 | 8388608;
                            Unit unit57 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f145 = f215;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 56:
                            f68 = f112;
                            str43 = str69;
                            Float f216 = (Float) cVarB.y(serialDescriptor, 56, n.e, f146);
                            i12 = i17 | 16777216;
                            Unit unit58 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f146 = f216;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 57:
                            f68 = f112;
                            str43 = str69;
                            Float f217 = (Float) cVarB.y(serialDescriptor, 57, n.e, f147);
                            i12 = i17 | 33554432;
                            Unit unit59 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f147 = f217;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 58:
                            f68 = f112;
                            str43 = str69;
                            List list40 = (List) cVarB.y(serialDescriptor, 58, k.d, list30);
                            i12 = i17 | 67108864;
                            Unit unit60 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            list30 = list40;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 59:
                            f68 = f112;
                            str43 = str69;
                            Float f218 = (Float) cVarB.y(serialDescriptor, 59, n.e, f148);
                            i12 = i17 | 134217728;
                            Unit unit61 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f148 = f218;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 60:
                            f68 = f112;
                            str43 = str69;
                            Float f219 = (Float) cVarB.y(serialDescriptor, 60, n.e, f149);
                            i12 = i17 | Op.c.SECRET_CHAT_TYPE;
                            Unit unit62 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f149 = f219;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 61:
                            f68 = f112;
                            str43 = str69;
                            List list41 = (List) cVarB.y(serialDescriptor, 61, k.d, list31);
                            i12 = i17 | 536870912;
                            Unit unit63 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            list31 = list41;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 62:
                            f68 = f112;
                            str43 = str69;
                            Float f220 = (Float) cVarB.y(serialDescriptor, 62, n.e, f150);
                            i12 = i17 | 1073741824;
                            Unit unit64 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f150 = f220;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 63:
                            f68 = f112;
                            str43 = str69;
                            Float f221 = (Float) cVarB.y(serialDescriptor, 63, n.e, f151);
                            i12 = i17 | Integer.MIN_VALUE;
                            Unit unit65 = Unit.a;
                            str87 = str87;
                            str86 = str86;
                            f151 = f221;
                            i4 = i20;
                            i17 = i12;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 64:
                            f67 = f112;
                            String str113 = str69;
                            String str114 = (String) cVarB.y(serialDescriptor, 64, Y0.a, str86);
                            Unit unit66 = Unit.a;
                            i4 = i20 | 1;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            str87 = str87;
                            bool8 = bool10;
                            str69 = str113;
                            str86 = str114;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            f112 = f67;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 65:
                            f68 = f112;
                            str43 = str69;
                            String str115 = (String) cVarB.y(serialDescriptor, 65, Y0.a, str87);
                            i20 |= 2;
                            Unit unit67 = Unit.a;
                            str87 = str115;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 66:
                            f68 = f112;
                            str43 = str69;
                            Float f222 = (Float) cVarB.y(serialDescriptor, 66, n.e, f152);
                            i20 |= 4;
                            Unit unit68 = Unit.a;
                            f152 = f222;
                            i4 = i20;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 67:
                            f68 = f112;
                            str43 = str69;
                            Boolean bool12 = (Boolean) cVarB.y(serialDescriptor, 67, xn.f.e, bool10);
                            Unit unit69 = Unit.a;
                            bool8 = bool12;
                            i4 = i20 | 8;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            str69 = str43;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 68:
                            f68 = f112;
                            String str116 = (String) cVarB.y(serialDescriptor, 68, Y0.a, str69);
                            Unit unit70 = Unit.a;
                            str69 = str116;
                            i4 = i20 | 16;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            f112 = f68;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 69:
                            str44 = str69;
                            Float f223 = (Float) cVarB.y(serialDescriptor, 69, n.e, f154);
                            Unit unit71 = Unit.a;
                            i4 = i20 | 32;
                            f154 = f223;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 70:
                            str44 = str69;
                            bool7 = (Boolean) cVarB.y(serialDescriptor, 70, xn.f.e, bool7);
                            i13 = i20 | 64;
                            Unit unit72 = Unit.a;
                            i4 = i13;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 71:
                            str44 = str69;
                            str68 = (String) cVarB.y(serialDescriptor, 71, Y0.a, str68);
                            i13 = i20 | EnumC2825b.GCM_TAG_BITS_LENGTH;
                            Unit unit722 = Unit.a;
                            i4 = i13;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 72:
                            str44 = str69;
                            f114 = (Float) cVarB.y(serialDescriptor, 72, n.e, f114);
                            i13 = i20 | 256;
                            Unit unit7222 = Unit.a;
                            i4 = i13;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 73:
                            str44 = str69;
                            str88 = (String) cVarB.y(serialDescriptor, 73, Y0.a, str88);
                            i13 = i20 | 512;
                            Unit unit72222 = Unit.a;
                            i4 = i13;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 74:
                            str44 = str69;
                            f113 = (Float) cVarB.y(serialDescriptor, 74, n.e, f113);
                            i13 = i20 | 1024;
                            Unit unit722222 = Unit.a;
                            i4 = i13;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 75:
                            str44 = str69;
                            str67 = (String) cVarB.y(serialDescriptor, 75, Y0.a, str67);
                            i13 = i20 | 2048;
                            Unit unit7222222 = Unit.a;
                            i4 = i13;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 76:
                            str44 = str69;
                            f112 = (Float) cVarB.y(serialDescriptor, 76, n.e, f112);
                            i13 = i20 | 4096;
                            Unit unit72222222 = Unit.a;
                            i4 = i13;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 77:
                            str44 = str69;
                            String str117 = (String) cVarB.y(serialDescriptor, 77, Y0.a, str70);
                            Unit unit73 = Unit.a;
                            i4 = i20 | 8192;
                            str70 = str117;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 78:
                            str44 = str69;
                            Float f224 = (Float) cVarB.y(serialDescriptor, 78, n.e, f153);
                            int i55 = i20 | Op.c.DELETED_ALL_CHAT_TYPE;
                            Unit unit74 = Unit.a;
                            i4 = i55;
                            f153 = f224;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        case 79:
                            str44 = str69;
                            Float f225 = (Float) cVarB.y(serialDescriptor, 79, n.e, f115);
                            int i56 = i20 | Op.c.OPENLINK_ILLEGAL_BLIND;
                            Unit unit75 = Unit.a;
                            i4 = i56;
                            f115 = f225;
                            str25 = str72;
                            str36 = str73;
                            str27 = str74;
                            str35 = str75;
                            str38 = str77;
                            str30 = str78;
                            str31 = str79;
                            str32 = str80;
                            str37 = str81;
                            i5 = i16;
                            f49 = f116;
                            bool8 = bool10;
                            str69 = str44;
                            i7 = i15;
                            universalContentDataDto2 = universalContentDataDto4;
                            i8 = i14;
                            universalStyleDataDto2 = universalStyleDataDto4;
                            str73 = str36;
                            str75 = str35;
                            i20 = i4;
                            str77 = str38;
                            str80 = str32;
                            str79 = str31;
                            universalStyleDataDto4 = universalStyleDataDto2;
                            str81 = str37;
                            str74 = str27;
                            i16 = i5;
                            f116 = f49;
                            str78 = str30;
                            i14 = i8;
                            universalContentDataDto4 = universalContentDataDto2;
                            i15 = i7;
                            str72 = str25;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                String str118 = str69;
                int i57 = i17;
                str = str71;
                str2 = str75;
                str3 = str67;
                str4 = str68;
                bool = bool7;
                f = f114;
                f2 = f116;
                f3 = f115;
                str5 = str70;
                f4 = f153;
                f5 = f154;
                f6 = f117;
                str6 = str88;
                str7 = str81;
                str8 = str80;
                str9 = str79;
                str10 = str72;
                universalContentDataDto = universalContentDataDto4;
                universalStyleDataDto = universalStyleDataDto4;
                list = list22;
                str11 = str74;
                i = i16;
                str12 = str76;
                str13 = str78;
                str14 = str73;
                str15 = str77;
                str16 = str82;
                f7 = f118;
                str17 = str83;
                f8 = f119;
                bool2 = bool9;
                list2 = list23;
                f9 = f120;
                f10 = f121;
                f11 = f122;
                f12 = f123;
                list3 = list24;
                f13 = f124;
                f14 = f125;
                f15 = f126;
                f16 = f127;
                str18 = str84;
                f17 = f128;
                list4 = list25;
                f18 = f129;
                f19 = f130;
                f20 = f131;
                list5 = list26;
                f21 = f132;
                f22 = f133;
                f23 = f134;
                f24 = f135;
                str19 = str85;
                list6 = list27;
                f25 = f136;
                f26 = f137;
                f27 = f138;
                f28 = f113;
                f29 = f139;
                list7 = list28;
                f30 = f140;
                f31 = f141;
                f32 = f142;
                f33 = f143;
                list8 = list29;
                f34 = f144;
                f35 = f145;
                f36 = f146;
                f37 = f147;
                list9 = list30;
                f38 = f148;
                f39 = f149;
                list10 = list31;
                f40 = f150;
                f41 = f151;
                str20 = str87;
                str21 = str86;
                f42 = f152;
                bool3 = bool8;
                str22 = str118;
                f43 = f112;
                i2 = i57;
                i3 = i20;
            }
            cVarB.c(serialDescriptor);
            return new UniversalLayoutDataDto(i, i2, i3, str, str10, universalContentDataDto, universalStyleDataDto, list, str14, str11, str2, str12, str15, str13, str9, str8, str7, str16, f2, f6, f7, str17, f8, bool2, list2, f9, f10, f11, f12, list3, f13, f14, f15, f16, str18, list4, f17, f18, f19, f20, list5, f21, f22, f23, f24, str19, list6, f25, f26, f27, f29, list7, f30, f31, f32, f33, list8, f34, f35, f36, f37, list9, f38, f39, list10, f40, f41, str21, str20, f42, bool3, str22, f5, bool, str4, f, str6, f28, str3, f43, str5, f4, f3, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, UniversalLayoutDataDto value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            UniversalLayoutDataDto.B0(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            KSerializer<?> kSerializerU = Ny0.a.u(y0);
            KSerializer<?> kSerializerU2 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU3 = Ny0.a.u(i.c);
            KSerializer<?> kSerializerU4 = Ny0.a.u(s.c);
            KSerializer<?> kSerializerU5 = Ny0.a.u(new f(a));
            KSerializer<?> kSerializerU6 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU7 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU8 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU9 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU10 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU11 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU12 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU13 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU14 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU15 = Ny0.a.u(y0);
            n nVar = n.e;
            KSerializer<?> kSerializerU16 = Ny0.a.u(nVar);
            KSerializer<?> kSerializerU17 = Ny0.a.u(nVar);
            KSerializer<?> kSerializerU18 = Ny0.a.u(nVar);
            KSerializer<?> kSerializerU19 = Ny0.a.u(y0);
            KSerializer<?> kSerializerU20 = Ny0.a.u(nVar);
            xn.f fVar = xn.f.e;
            KSerializer<?> kSerializerU21 = Ny0.a.u(fVar);
            k kVar = k.d;
            return new KSerializer[]{kSerializerU, kSerializerU2, kSerializerU3, kSerializerU4, kSerializerU5, kSerializerU6, kSerializerU7, kSerializerU8, kSerializerU9, kSerializerU10, kSerializerU11, kSerializerU12, kSerializerU13, kSerializerU14, kSerializerU15, kSerializerU16, kSerializerU17, kSerializerU18, kSerializerU19, kSerializerU20, kSerializerU21, Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(y0), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(y0), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(kVar), Ny0.a.u(nVar), Ny0.a.u(nVar), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(nVar), Ny0.a.u(fVar), Ny0.a.u(y0), Ny0.a.u(nVar), Ny0.a.u(fVar), Ny0.a.u(y0), Ny0.a.u(nVar), Ny0.a.u(y0), Ny0.a.u(nVar), Ny0.a.u(y0), Ny0.a.u(nVar), Ny0.a.u(y0), Ny0.a.u(nVar), Ny0.a.u(nVar)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public UniversalLayoutDataDto() {
        this((String) null, (String) null, (UniversalContentDataDto) null, (UniversalStyleDataDto) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Float) null, (Float) null, (Float) null, (String) null, (Float) null, (Boolean) null, (List) null, (Float) null, (Float) null, (Float) null, (Float) null, (List) null, (Float) null, (Float) null, (Float) null, (Float) null, (String) null, (List) null, (Float) null, (Float) null, (Float) null, (Float) null, (List) null, (Float) null, (Float) null, (Float) null, (Float) null, (String) null, (List) null, (Float) null, (Float) null, (Float) null, (Float) null, (List) null, (Float) null, (Float) null, (Float) null, (Float) null, (List) null, (Float) null, (Float) null, (Float) null, (Float) null, (List) null, (Float) null, (Float) null, (List) null, (Float) null, (Float) null, (String) null, (String) null, (Float) null, (Boolean) null, (String) null, (Float) null, (Boolean) null, (String) null, (Float) null, (String) null, (Float) null, (String) null, (Float) null, (String) null, (Float) null, (Float) null, -1, -1, 65535, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void B0(UniversalLayoutDataDto self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.id != null) {
            output.z(serialDesc, 0, Y0.a, self.id);
        }
        if (output.o(serialDesc, 1) || self.type != null) {
            output.z(serialDesc, 1, Y0.a, self.type);
        }
        if (output.o(serialDesc, 2) || self.value != null) {
            output.z(serialDesc, 2, i.c, self.value);
        }
        if (output.o(serialDesc, 3) || self.style != null) {
            output.z(serialDesc, 3, s.c, self.style);
        }
        if (output.o(serialDesc, 4) || self.children != null) {
            output.z(serialDesc, 4, new f(a.a), self.children);
        }
        if (output.o(serialDesc, 5) || self.direction != null) {
            output.z(serialDesc, 5, Y0.a, self.direction);
        }
        if (output.o(serialDesc, 6) || self.flexDirection != null) {
            output.z(serialDesc, 6, Y0.a, self.flexDirection);
        }
        if (output.o(serialDesc, 7) || self.justifyContent != null) {
            output.z(serialDesc, 7, Y0.a, self.justifyContent);
        }
        if (output.o(serialDesc, 8) || self.alignContent != null) {
            output.z(serialDesc, 8, Y0.a, self.alignContent);
        }
        if (output.o(serialDesc, 9) || self.alignItems != null) {
            output.z(serialDesc, 9, Y0.a, self.alignItems);
        }
        if (output.o(serialDesc, 10) || self.alignSelf != null) {
            output.z(serialDesc, 10, Y0.a, self.alignSelf);
        }
        if (output.o(serialDesc, 11) || self.positionType != null) {
            output.z(serialDesc, 11, Y0.a, self.positionType);
        }
        if (output.o(serialDesc, 12) || self.flexWrap != null) {
            output.z(serialDesc, 12, Y0.a, self.flexWrap);
        }
        if (output.o(serialDesc, 13) || self.overflow != null) {
            output.z(serialDesc, 13, Y0.a, self.overflow);
        }
        if (output.o(serialDesc, 14) || self.display != null) {
            output.z(serialDesc, 14, Y0.a, self.display);
        }
        if (output.o(serialDesc, 15) || self.flex != null) {
            output.z(serialDesc, 15, n.e, self.flex);
        }
        if (output.o(serialDesc, 16) || self.flexGrow != null) {
            output.z(serialDesc, 16, n.e, self.flexGrow);
        }
        if (output.o(serialDesc, 17) || self.flexShrink != null) {
            output.z(serialDesc, 17, n.e, self.flexShrink);
        }
        if (output.o(serialDesc, 18) || self.flexBasis != null) {
            output.z(serialDesc, 18, Y0.a, self.flexBasis);
        }
        if (output.o(serialDesc, 19) || self.flexBasisPercent != null) {
            output.z(serialDesc, 19, n.e, self.flexBasisPercent);
        }
        if (output.o(serialDesc, 20) || self.flexBasisAuto != null) {
            output.z(serialDesc, 20, xn.f.e, self.flexBasisAuto);
        }
        if (output.o(serialDesc, 21) || self.position != null) {
            output.z(serialDesc, 21, k.d, self.position);
        }
        if (output.o(serialDesc, 22) || self.positionTop != null) {
            output.z(serialDesc, 22, n.e, self.positionTop);
        }
        if (output.o(serialDesc, 23) || self.positionRight != null) {
            output.z(serialDesc, 23, n.e, self.positionRight);
        }
        if (output.o(serialDesc, 24) || self.positionBottom != null) {
            output.z(serialDesc, 24, n.e, self.positionBottom);
        }
        if (output.o(serialDesc, 25) || self.positionLeft != null) {
            output.z(serialDesc, 25, n.e, self.positionLeft);
        }
        if (output.o(serialDesc, 26) || self.positionPercent != null) {
            output.z(serialDesc, 26, k.d, self.positionPercent);
        }
        if (output.o(serialDesc, 27) || self.positionPercentTop != null) {
            output.z(serialDesc, 27, n.e, self.positionPercentTop);
        }
        if (output.o(serialDesc, 28) || self.positionPercentRight != null) {
            output.z(serialDesc, 28, n.e, self.positionPercentRight);
        }
        if (output.o(serialDesc, 29) || self.positionPercentBottom != null) {
            output.z(serialDesc, 29, n.e, self.positionPercentBottom);
        }
        if (output.o(serialDesc, 30) || self.positionPercentLeft != null) {
            output.z(serialDesc, 30, n.e, self.positionPercentLeft);
        }
        if (output.o(serialDesc, 31) || self.positionAuto != null) {
            output.z(serialDesc, 31, Y0.a, self.positionAuto);
        }
        if (output.o(serialDesc, 32) || self.margin != null) {
            output.z(serialDesc, 32, k.d, self.margin);
        }
        if (output.o(serialDesc, 33) || self.marginTop != null) {
            output.z(serialDesc, 33, n.e, self.marginTop);
        }
        if (output.o(serialDesc, 34) || self.marginRight != null) {
            output.z(serialDesc, 34, n.e, self.marginRight);
        }
        if (output.o(serialDesc, 35) || self.marginBottom != null) {
            output.z(serialDesc, 35, n.e, self.marginBottom);
        }
        if (output.o(serialDesc, 36) || self.marginLeft != null) {
            output.z(serialDesc, 36, n.e, self.marginLeft);
        }
        if (output.o(serialDesc, 37) || self.marginPercent != null) {
            output.z(serialDesc, 37, k.d, self.marginPercent);
        }
        if (output.o(serialDesc, 38) || self.marginPercentTop != null) {
            output.z(serialDesc, 38, n.e, self.marginPercentTop);
        }
        if (output.o(serialDesc, 39) || self.marginPercentRight != null) {
            output.z(serialDesc, 39, n.e, self.marginPercentRight);
        }
        if (output.o(serialDesc, 40) || self.marginPercentBottom != null) {
            output.z(serialDesc, 40, n.e, self.marginPercentBottom);
        }
        if (output.o(serialDesc, 41) || self.marginPercentLeft != null) {
            output.z(serialDesc, 41, n.e, self.marginPercentLeft);
        }
        if (output.o(serialDesc, 42) || self.marginAuto != null) {
            output.z(serialDesc, 42, Y0.a, self.marginAuto);
        }
        if (output.o(serialDesc, 43) || self.padding != null) {
            output.z(serialDesc, 43, k.d, self.padding);
        }
        if (output.o(serialDesc, 44) || self.paddingTop != null) {
            output.z(serialDesc, 44, n.e, self.paddingTop);
        }
        if (output.o(serialDesc, 45) || self.paddingRight != null) {
            output.z(serialDesc, 45, n.e, self.paddingRight);
        }
        if (output.o(serialDesc, 46) || self.paddingBottom != null) {
            output.z(serialDesc, 46, n.e, self.paddingBottom);
        }
        if (output.o(serialDesc, 47) || self.paddingLeft != null) {
            output.z(serialDesc, 47, n.e, self.paddingLeft);
        }
        if (output.o(serialDesc, 48) || self.paddingPercent != null) {
            output.z(serialDesc, 48, k.d, self.paddingPercent);
        }
        if (output.o(serialDesc, 49) || self.paddingPercentTop != null) {
            output.z(serialDesc, 49, n.e, self.paddingPercentTop);
        }
        if (output.o(serialDesc, 50) || self.paddingPercentRight != null) {
            output.z(serialDesc, 50, n.e, self.paddingPercentRight);
        }
        if (output.o(serialDesc, 51) || self.paddingPercentBottom != null) {
            output.z(serialDesc, 51, n.e, self.paddingPercentBottom);
        }
        if (output.o(serialDesc, 52) || self.paddingPercentLeft != null) {
            output.z(serialDesc, 52, n.e, self.paddingPercentLeft);
        }
        if (output.o(serialDesc, 53) || self.border != null) {
            output.z(serialDesc, 53, k.d, self.border);
        }
        if (output.o(serialDesc, 54) || self.borderTop != null) {
            output.z(serialDesc, 54, n.e, self.borderTop);
        }
        if (output.o(serialDesc, 55) || self.borderRight != null) {
            output.z(serialDesc, 55, n.e, self.borderRight);
        }
        if (output.o(serialDesc, 56) || self.borderBottom != null) {
            output.z(serialDesc, 56, n.e, self.borderBottom);
        }
        if (output.o(serialDesc, 57) || self.borderLeft != null) {
            output.z(serialDesc, 57, n.e, self.borderLeft);
        }
        if (output.o(serialDesc, 58) || self.gap != null) {
            output.z(serialDesc, 58, k.d, self.gap);
        }
        if (output.o(serialDesc, 59) || self.gapColumn != null) {
            output.z(serialDesc, 59, n.e, self.gapColumn);
        }
        if (output.o(serialDesc, 60) || self.gapRow != null) {
            output.z(serialDesc, 60, n.e, self.gapRow);
        }
        if (output.o(serialDesc, 61) || self.gapPercent != null) {
            output.z(serialDesc, 61, k.d, self.gapPercent);
        }
        if (output.o(serialDesc, 62) || self.gapPercentColumn != null) {
            output.z(serialDesc, 62, n.e, self.gapPercentColumn);
        }
        if (output.o(serialDesc, 63) || self.gapPercentRow != null) {
            output.z(serialDesc, 63, n.e, self.gapPercentRow);
        }
        if (output.o(serialDesc, 64) || self.boxSizing != null) {
            output.z(serialDesc, 64, Y0.a, self.boxSizing);
        }
        if (output.o(serialDesc, 65) || self.width != null) {
            output.z(serialDesc, 65, Y0.a, self.width);
        }
        if (output.o(serialDesc, 66) || self.widthPercent != null) {
            output.z(serialDesc, 66, n.e, self.widthPercent);
        }
        if (output.o(serialDesc, 67) || self.widthAuto != null) {
            output.z(serialDesc, 67, xn.f.e, self.widthAuto);
        }
        if (output.o(serialDesc, 68) || self.height != null) {
            output.z(serialDesc, 68, Y0.a, self.height);
        }
        if (output.o(serialDesc, 69) || self.heightPercent != null) {
            output.z(serialDesc, 69, n.e, self.heightPercent);
        }
        if (output.o(serialDesc, 70) || self.heightAuto != null) {
            output.z(serialDesc, 70, xn.f.e, self.heightAuto);
        }
        if (output.o(serialDesc, 71) || self.minWidth != null) {
            output.z(serialDesc, 71, Y0.a, self.minWidth);
        }
        if (output.o(serialDesc, 72) || self.minWidthPercent != null) {
            output.z(serialDesc, 72, n.e, self.minWidthPercent);
        }
        if (output.o(serialDesc, 73) || self.minHeight != null) {
            output.z(serialDesc, 73, Y0.a, self.minHeight);
        }
        if (output.o(serialDesc, 74) || self.minHeightPercent != null) {
            output.z(serialDesc, 74, n.e, self.minHeightPercent);
        }
        if (output.o(serialDesc, 75) || self.maxWidth != null) {
            output.z(serialDesc, 75, Y0.a, self.maxWidth);
        }
        if (output.o(serialDesc, 76) || self.maxWidthPercent != null) {
            output.z(serialDesc, 76, n.e, self.maxWidthPercent);
        }
        if (output.o(serialDesc, 77) || self.maxHeight != null) {
            output.z(serialDesc, 77, Y0.a, self.maxHeight);
        }
        if (output.o(serialDesc, 78) || self.maxHeightPercent != null) {
            output.z(serialDesc, 78, n.e, self.maxHeightPercent);
        }
        if (!output.o(serialDesc, 79) && self.aspectRatio == null) {
            return;
        }
        output.z(serialDesc, 79, n.e, self.aspectRatio);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Float getGapRow() {
        return this.gapRow;
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public final Float getWidthPercent() {
        return this.widthPercent;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final Boolean getHeightAuto() {
        return this.heightAuto;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final Float getHeightPercent() {
        return this.heightPercent;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final String getJustifyContent() {
        return this.justifyContent;
    }

    public final List<Float> G() {
        return this.margin;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final String getMarginAuto() {
        return this.marginAuto;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final Float getMarginBottom() {
        return this.marginBottom;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final Float getMarginLeft() {
        return this.marginLeft;
    }

    public final List<Float> K() {
        return this.marginPercent;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final Float getMarginPercentBottom() {
        return this.marginPercentBottom;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final Float getMarginPercentLeft() {
        return this.marginPercentLeft;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final Float getMarginPercentRight() {
        return this.marginPercentRight;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final Float getMarginPercentTop() {
        return this.marginPercentTop;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final Float getMarginRight() {
        return this.marginRight;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final Float getMarginTop() {
        return this.marginTop;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final String getMaxHeight() {
        return this.maxHeight;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final Float getMaxHeightPercent() {
        return this.maxHeightPercent;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final String getMaxWidth() {
        return this.maxWidth;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final Float getMaxWidthPercent() {
        return this.maxWidthPercent;
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final String getMinHeight() {
        return this.minHeight;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final Float getMinHeightPercent() {
        return this.minHeightPercent;
    }

    /* JADX INFO: renamed from: X, reason: from getter */
    public final String getMinWidth() {
        return this.minWidth;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final Float getMinWidthPercent() {
        return this.minWidthPercent;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final String getOverflow() {
        return this.overflow;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAlignContent() {
        return this.alignContent;
    }

    public final List<Float> a0() {
        return this.padding;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAlignItems() {
        return this.alignItems;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final Float getPaddingBottom() {
        return this.paddingBottom;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAlignSelf() {
        return this.alignSelf;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final Float getPaddingLeft() {
        return this.paddingLeft;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Float getAspectRatio() {
        return this.aspectRatio;
    }

    public final List<Float> d0() {
        return this.paddingPercent;
    }

    public final List<Float> e() {
        return this.border;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final Float getPaddingPercentBottom() {
        return this.paddingPercentBottom;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalLayoutDataDto)) {
            return false;
        }
        UniversalLayoutDataDto universalLayoutDataDto = (UniversalLayoutDataDto) other;
        return Intrinsics.e(this.id, universalLayoutDataDto.id) && Intrinsics.e(this.type, universalLayoutDataDto.type) && Intrinsics.e(this.value, universalLayoutDataDto.value) && Intrinsics.e(this.style, universalLayoutDataDto.style) && Intrinsics.e(this.children, universalLayoutDataDto.children) && Intrinsics.e(this.direction, universalLayoutDataDto.direction) && Intrinsics.e(this.flexDirection, universalLayoutDataDto.flexDirection) && Intrinsics.e(this.justifyContent, universalLayoutDataDto.justifyContent) && Intrinsics.e(this.alignContent, universalLayoutDataDto.alignContent) && Intrinsics.e(this.alignItems, universalLayoutDataDto.alignItems) && Intrinsics.e(this.alignSelf, universalLayoutDataDto.alignSelf) && Intrinsics.e(this.positionType, universalLayoutDataDto.positionType) && Intrinsics.e(this.flexWrap, universalLayoutDataDto.flexWrap) && Intrinsics.e(this.overflow, universalLayoutDataDto.overflow) && Intrinsics.e(this.display, universalLayoutDataDto.display) && Intrinsics.e(this.flex, universalLayoutDataDto.flex) && Intrinsics.e(this.flexGrow, universalLayoutDataDto.flexGrow) && Intrinsics.e(this.flexShrink, universalLayoutDataDto.flexShrink) && Intrinsics.e(this.flexBasis, universalLayoutDataDto.flexBasis) && Intrinsics.e(this.flexBasisPercent, universalLayoutDataDto.flexBasisPercent) && Intrinsics.e(this.flexBasisAuto, universalLayoutDataDto.flexBasisAuto) && Intrinsics.e(this.position, universalLayoutDataDto.position) && Intrinsics.e(this.positionTop, universalLayoutDataDto.positionTop) && Intrinsics.e(this.positionRight, universalLayoutDataDto.positionRight) && Intrinsics.e(this.positionBottom, universalLayoutDataDto.positionBottom) && Intrinsics.e(this.positionLeft, universalLayoutDataDto.positionLeft) && Intrinsics.e(this.positionPercent, universalLayoutDataDto.positionPercent) && Intrinsics.e(this.positionPercentTop, universalLayoutDataDto.positionPercentTop) && Intrinsics.e(this.positionPercentRight, universalLayoutDataDto.positionPercentRight) && Intrinsics.e(this.positionPercentBottom, universalLayoutDataDto.positionPercentBottom) && Intrinsics.e(this.positionPercentLeft, universalLayoutDataDto.positionPercentLeft) && Intrinsics.e(this.positionAuto, universalLayoutDataDto.positionAuto) && Intrinsics.e(this.margin, universalLayoutDataDto.margin) && Intrinsics.e(this.marginTop, universalLayoutDataDto.marginTop) && Intrinsics.e(this.marginRight, universalLayoutDataDto.marginRight) && Intrinsics.e(this.marginBottom, universalLayoutDataDto.marginBottom) && Intrinsics.e(this.marginLeft, universalLayoutDataDto.marginLeft) && Intrinsics.e(this.marginPercent, universalLayoutDataDto.marginPercent) && Intrinsics.e(this.marginPercentTop, universalLayoutDataDto.marginPercentTop) && Intrinsics.e(this.marginPercentRight, universalLayoutDataDto.marginPercentRight) && Intrinsics.e(this.marginPercentBottom, universalLayoutDataDto.marginPercentBottom) && Intrinsics.e(this.marginPercentLeft, universalLayoutDataDto.marginPercentLeft) && Intrinsics.e(this.marginAuto, universalLayoutDataDto.marginAuto) && Intrinsics.e(this.padding, universalLayoutDataDto.padding) && Intrinsics.e(this.paddingTop, universalLayoutDataDto.paddingTop) && Intrinsics.e(this.paddingRight, universalLayoutDataDto.paddingRight) && Intrinsics.e(this.paddingBottom, universalLayoutDataDto.paddingBottom) && Intrinsics.e(this.paddingLeft, universalLayoutDataDto.paddingLeft) && Intrinsics.e(this.paddingPercent, universalLayoutDataDto.paddingPercent) && Intrinsics.e(this.paddingPercentTop, universalLayoutDataDto.paddingPercentTop) && Intrinsics.e(this.paddingPercentRight, universalLayoutDataDto.paddingPercentRight) && Intrinsics.e(this.paddingPercentBottom, universalLayoutDataDto.paddingPercentBottom) && Intrinsics.e(this.paddingPercentLeft, universalLayoutDataDto.paddingPercentLeft) && Intrinsics.e(this.border, universalLayoutDataDto.border) && Intrinsics.e(this.borderTop, universalLayoutDataDto.borderTop) && Intrinsics.e(this.borderRight, universalLayoutDataDto.borderRight) && Intrinsics.e(this.borderBottom, universalLayoutDataDto.borderBottom) && Intrinsics.e(this.borderLeft, universalLayoutDataDto.borderLeft) && Intrinsics.e(this.gap, universalLayoutDataDto.gap) && Intrinsics.e(this.gapColumn, universalLayoutDataDto.gapColumn) && Intrinsics.e(this.gapRow, universalLayoutDataDto.gapRow) && Intrinsics.e(this.gapPercent, universalLayoutDataDto.gapPercent) && Intrinsics.e(this.gapPercentColumn, universalLayoutDataDto.gapPercentColumn) && Intrinsics.e(this.gapPercentRow, universalLayoutDataDto.gapPercentRow) && Intrinsics.e(this.boxSizing, universalLayoutDataDto.boxSizing) && Intrinsics.e(this.width, universalLayoutDataDto.width) && Intrinsics.e(this.widthPercent, universalLayoutDataDto.widthPercent) && Intrinsics.e(this.widthAuto, universalLayoutDataDto.widthAuto) && Intrinsics.e(this.height, universalLayoutDataDto.height) && Intrinsics.e(this.heightPercent, universalLayoutDataDto.heightPercent) && Intrinsics.e(this.heightAuto, universalLayoutDataDto.heightAuto) && Intrinsics.e(this.minWidth, universalLayoutDataDto.minWidth) && Intrinsics.e(this.minWidthPercent, universalLayoutDataDto.minWidthPercent) && Intrinsics.e(this.minHeight, universalLayoutDataDto.minHeight) && Intrinsics.e(this.minHeightPercent, universalLayoutDataDto.minHeightPercent) && Intrinsics.e(this.maxWidth, universalLayoutDataDto.maxWidth) && Intrinsics.e(this.maxWidthPercent, universalLayoutDataDto.maxWidthPercent) && Intrinsics.e(this.maxHeight, universalLayoutDataDto.maxHeight) && Intrinsics.e(this.maxHeightPercent, universalLayoutDataDto.maxHeightPercent) && Intrinsics.e(this.aspectRatio, universalLayoutDataDto.aspectRatio);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Float getBorderBottom() {
        return this.borderBottom;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final Float getPaddingPercentLeft() {
        return this.paddingPercentLeft;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Float getBorderLeft() {
        return this.borderLeft;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final Float getPaddingPercentRight() {
        return this.paddingPercentRight;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Float getBorderRight() {
        return this.borderRight;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final Float getPaddingPercentTop() {
        return this.paddingPercentTop;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UniversalContentDataDto universalContentDataDto = this.value;
        int iHashCode3 = (iHashCode2 + (universalContentDataDto == null ? 0 : universalContentDataDto.hashCode())) * 31;
        UniversalStyleDataDto universalStyleDataDto = this.style;
        int iHashCode4 = (iHashCode3 + (universalStyleDataDto == null ? 0 : universalStyleDataDto.hashCode())) * 31;
        List<UniversalLayoutDataDto> list = this.children;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.direction;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.flexDirection;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.justifyContent;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.alignContent;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.alignItems;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.alignSelf;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.positionType;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.flexWrap;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.overflow;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.display;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Float f = this.flex;
        int iHashCode16 = (iHashCode15 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.flexGrow;
        int iHashCode17 = (iHashCode16 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.flexShrink;
        int iHashCode18 = (iHashCode17 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str13 = this.flexBasis;
        int iHashCode19 = (iHashCode18 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Float f4 = this.flexBasisPercent;
        int iHashCode20 = (iHashCode19 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Boolean bool = this.flexBasisAuto;
        int iHashCode21 = (iHashCode20 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Float> list2 = this.position;
        int iHashCode22 = (iHashCode21 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Float f5 = this.positionTop;
        int iHashCode23 = (iHashCode22 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.positionRight;
        int iHashCode24 = (iHashCode23 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.positionBottom;
        int iHashCode25 = (iHashCode24 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.positionLeft;
        int iHashCode26 = (iHashCode25 + (f8 == null ? 0 : f8.hashCode())) * 31;
        List<Float> list3 = this.positionPercent;
        int iHashCode27 = (iHashCode26 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Float f9 = this.positionPercentTop;
        int iHashCode28 = (iHashCode27 + (f9 == null ? 0 : f9.hashCode())) * 31;
        Float f10 = this.positionPercentRight;
        int iHashCode29 = (iHashCode28 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.positionPercentBottom;
        int iHashCode30 = (iHashCode29 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Float f12 = this.positionPercentLeft;
        int iHashCode31 = (iHashCode30 + (f12 == null ? 0 : f12.hashCode())) * 31;
        String str14 = this.positionAuto;
        int iHashCode32 = (iHashCode31 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<Float> list4 = this.margin;
        int iHashCode33 = (iHashCode32 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Float f13 = this.marginTop;
        int iHashCode34 = (iHashCode33 + (f13 == null ? 0 : f13.hashCode())) * 31;
        Float f14 = this.marginRight;
        int iHashCode35 = (iHashCode34 + (f14 == null ? 0 : f14.hashCode())) * 31;
        Float f15 = this.marginBottom;
        int iHashCode36 = (iHashCode35 + (f15 == null ? 0 : f15.hashCode())) * 31;
        Float f16 = this.marginLeft;
        int iHashCode37 = (iHashCode36 + (f16 == null ? 0 : f16.hashCode())) * 31;
        List<Float> list5 = this.marginPercent;
        int iHashCode38 = (iHashCode37 + (list5 == null ? 0 : list5.hashCode())) * 31;
        Float f17 = this.marginPercentTop;
        int iHashCode39 = (iHashCode38 + (f17 == null ? 0 : f17.hashCode())) * 31;
        Float f18 = this.marginPercentRight;
        int iHashCode40 = (iHashCode39 + (f18 == null ? 0 : f18.hashCode())) * 31;
        Float f19 = this.marginPercentBottom;
        int iHashCode41 = (iHashCode40 + (f19 == null ? 0 : f19.hashCode())) * 31;
        Float f20 = this.marginPercentLeft;
        int iHashCode42 = (iHashCode41 + (f20 == null ? 0 : f20.hashCode())) * 31;
        String str15 = this.marginAuto;
        int iHashCode43 = (iHashCode42 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<Float> list6 = this.padding;
        int iHashCode44 = (iHashCode43 + (list6 == null ? 0 : list6.hashCode())) * 31;
        Float f21 = this.paddingTop;
        int iHashCode45 = (iHashCode44 + (f21 == null ? 0 : f21.hashCode())) * 31;
        Float f22 = this.paddingRight;
        int iHashCode46 = (iHashCode45 + (f22 == null ? 0 : f22.hashCode())) * 31;
        Float f23 = this.paddingBottom;
        int iHashCode47 = (iHashCode46 + (f23 == null ? 0 : f23.hashCode())) * 31;
        Float f24 = this.paddingLeft;
        int iHashCode48 = (iHashCode47 + (f24 == null ? 0 : f24.hashCode())) * 31;
        List<Float> list7 = this.paddingPercent;
        int iHashCode49 = (iHashCode48 + (list7 == null ? 0 : list7.hashCode())) * 31;
        Float f25 = this.paddingPercentTop;
        int iHashCode50 = (iHashCode49 + (f25 == null ? 0 : f25.hashCode())) * 31;
        Float f26 = this.paddingPercentRight;
        int iHashCode51 = (iHashCode50 + (f26 == null ? 0 : f26.hashCode())) * 31;
        Float f27 = this.paddingPercentBottom;
        int iHashCode52 = (iHashCode51 + (f27 == null ? 0 : f27.hashCode())) * 31;
        Float f28 = this.paddingPercentLeft;
        int iHashCode53 = (iHashCode52 + (f28 == null ? 0 : f28.hashCode())) * 31;
        List<Float> list8 = this.border;
        int iHashCode54 = (iHashCode53 + (list8 == null ? 0 : list8.hashCode())) * 31;
        Float f29 = this.borderTop;
        int iHashCode55 = (iHashCode54 + (f29 == null ? 0 : f29.hashCode())) * 31;
        Float f30 = this.borderRight;
        int iHashCode56 = (iHashCode55 + (f30 == null ? 0 : f30.hashCode())) * 31;
        Float f31 = this.borderBottom;
        int iHashCode57 = (iHashCode56 + (f31 == null ? 0 : f31.hashCode())) * 31;
        Float f32 = this.borderLeft;
        int iHashCode58 = (iHashCode57 + (f32 == null ? 0 : f32.hashCode())) * 31;
        List<Float> list9 = this.gap;
        int iHashCode59 = (iHashCode58 + (list9 == null ? 0 : list9.hashCode())) * 31;
        Float f33 = this.gapColumn;
        int iHashCode60 = (iHashCode59 + (f33 == null ? 0 : f33.hashCode())) * 31;
        Float f34 = this.gapRow;
        int iHashCode61 = (iHashCode60 + (f34 == null ? 0 : f34.hashCode())) * 31;
        List<Float> list10 = this.gapPercent;
        int iHashCode62 = (iHashCode61 + (list10 == null ? 0 : list10.hashCode())) * 31;
        Float f35 = this.gapPercentColumn;
        int iHashCode63 = (iHashCode62 + (f35 == null ? 0 : f35.hashCode())) * 31;
        Float f36 = this.gapPercentRow;
        int iHashCode64 = (iHashCode63 + (f36 == null ? 0 : f36.hashCode())) * 31;
        String str16 = this.boxSizing;
        int iHashCode65 = (iHashCode64 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.width;
        int iHashCode66 = (iHashCode65 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Float f37 = this.widthPercent;
        int iHashCode67 = (iHashCode66 + (f37 == null ? 0 : f37.hashCode())) * 31;
        Boolean bool2 = this.widthAuto;
        int iHashCode68 = (iHashCode67 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str18 = this.height;
        int iHashCode69 = (iHashCode68 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Float f38 = this.heightPercent;
        int iHashCode70 = (iHashCode69 + (f38 == null ? 0 : f38.hashCode())) * 31;
        Boolean bool3 = this.heightAuto;
        int iHashCode71 = (iHashCode70 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str19 = this.minWidth;
        int iHashCode72 = (iHashCode71 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Float f39 = this.minWidthPercent;
        int iHashCode73 = (iHashCode72 + (f39 == null ? 0 : f39.hashCode())) * 31;
        String str20 = this.minHeight;
        int iHashCode74 = (iHashCode73 + (str20 == null ? 0 : str20.hashCode())) * 31;
        Float f40 = this.minHeightPercent;
        int iHashCode75 = (iHashCode74 + (f40 == null ? 0 : f40.hashCode())) * 31;
        String str21 = this.maxWidth;
        int iHashCode76 = (iHashCode75 + (str21 == null ? 0 : str21.hashCode())) * 31;
        Float f41 = this.maxWidthPercent;
        int iHashCode77 = (iHashCode76 + (f41 == null ? 0 : f41.hashCode())) * 31;
        String str22 = this.maxHeight;
        int iHashCode78 = (iHashCode77 + (str22 == null ? 0 : str22.hashCode())) * 31;
        Float f42 = this.maxHeightPercent;
        int iHashCode79 = (iHashCode78 + (f42 == null ? 0 : f42.hashCode())) * 31;
        Float f43 = this.aspectRatio;
        return iHashCode79 + (f43 != null ? f43.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Float getBorderTop() {
        return this.borderTop;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final Float getPaddingRight() {
        return this.paddingRight;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getBoxSizing() {
        return this.boxSizing;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final Float getPaddingTop() {
        return this.paddingTop;
    }

    public final List<UniversalLayoutDataDto> k() {
        return this.children;
    }

    public final List<Float> k0() {
        return this.position;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final String getPositionAuto() {
        return this.positionAuto;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final Float getPositionBottom() {
        return this.positionBottom;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final Float getFlex() {
        return this.flex;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final Float getPositionLeft() {
        return this.positionLeft;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getFlexBasis() {
        return this.flexBasis;
    }

    public final List<Float> o0() {
        return this.positionPercent;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Boolean getFlexBasisAuto() {
        return this.flexBasisAuto;
    }

    /* JADX INFO: renamed from: p0, reason: from getter */
    public final Float getPositionPercentLeft() {
        return this.positionPercentLeft;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final Float getFlexBasisPercent() {
        return this.flexBasisPercent;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public final Float getPositionPercentRight() {
        return this.positionPercentRight;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getFlexDirection() {
        return this.flexDirection;
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public final Float getPositionPercentTop() {
        return this.positionPercentTop;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Float getFlexGrow() {
        return this.flexGrow;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    public final Float getPositionRight() {
        return this.positionRight;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final Float getFlexShrink() {
        return this.flexShrink;
    }

    /* JADX INFO: renamed from: t0, reason: from getter */
    public final Float getPositionTop() {
        return this.positionTop;
    }

    public String toString() {
        return "UniversalLayoutDataDto(id=" + this.id + ", type=" + this.type + ", value=" + this.value + ", style=" + this.style + ", children=" + this.children + ", direction=" + this.direction + ", flexDirection=" + this.flexDirection + ", justifyContent=" + this.justifyContent + ", alignContent=" + this.alignContent + ", alignItems=" + this.alignItems + ", alignSelf=" + this.alignSelf + ", positionType=" + this.positionType + ", flexWrap=" + this.flexWrap + ", overflow=" + this.overflow + ", display=" + this.display + ", flex=" + this.flex + ", flexGrow=" + this.flexGrow + ", flexShrink=" + this.flexShrink + ", flexBasis=" + this.flexBasis + ", flexBasisPercent=" + this.flexBasisPercent + ", flexBasisAuto=" + this.flexBasisAuto + ", position=" + this.position + ", positionTop=" + this.positionTop + ", positionRight=" + this.positionRight + ", positionBottom=" + this.positionBottom + ", positionLeft=" + this.positionLeft + ", positionPercent=" + this.positionPercent + ", positionPercentTop=" + this.positionPercentTop + ", positionPercentRight=" + this.positionPercentRight + ", positionPercentBottom=" + this.positionPercentBottom + ", positionPercentLeft=" + this.positionPercentLeft + ", positionAuto=" + this.positionAuto + ", margin=" + this.margin + ", marginTop=" + this.marginTop + ", marginRight=" + this.marginRight + ", marginBottom=" + this.marginBottom + ", marginLeft=" + this.marginLeft + ", marginPercent=" + this.marginPercent + ", marginPercentTop=" + this.marginPercentTop + ", marginPercentRight=" + this.marginPercentRight + ", marginPercentBottom=" + this.marginPercentBottom + ", marginPercentLeft=" + this.marginPercentLeft + ", marginAuto=" + this.marginAuto + ", padding=" + this.padding + ", paddingTop=" + this.paddingTop + ", paddingRight=" + this.paddingRight + ", paddingBottom=" + this.paddingBottom + ", paddingLeft=" + this.paddingLeft + ", paddingPercent=" + this.paddingPercent + ", paddingPercentTop=" + this.paddingPercentTop + ", paddingPercentRight=" + this.paddingPercentRight + ", paddingPercentBottom=" + this.paddingPercentBottom + ", paddingPercentLeft=" + this.paddingPercentLeft + ", border=" + this.border + ", borderTop=" + this.borderTop + ", borderRight=" + this.borderRight + ", borderBottom=" + this.borderBottom + ", borderLeft=" + this.borderLeft + ", gap=" + this.gap + ", gapColumn=" + this.gapColumn + ", gapRow=" + this.gapRow + ", gapPercent=" + this.gapPercent + ", gapPercentColumn=" + this.gapPercentColumn + ", gapPercentRow=" + this.gapPercentRow + ", boxSizing=" + this.boxSizing + ", width=" + this.width + ", widthPercent=" + this.widthPercent + ", widthAuto=" + this.widthAuto + ", height=" + this.height + ", heightPercent=" + this.heightPercent + ", heightAuto=" + this.heightAuto + ", minWidth=" + this.minWidth + ", minWidthPercent=" + this.minWidthPercent + ", minHeight=" + this.minHeight + ", minHeightPercent=" + this.minHeightPercent + ", maxWidth=" + this.maxWidth + ", maxWidthPercent=" + this.maxWidthPercent + ", maxHeight=" + this.maxHeight + ", maxHeightPercent=" + this.maxHeightPercent + ", aspectRatio=" + this.aspectRatio + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getFlexWrap() {
        return this.flexWrap;
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public final String getPositionType() {
        return this.positionType;
    }

    public final List<Float> v() {
        return this.gap;
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final UniversalStyleDataDto getStyle() {
        return this.style;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Float getGapColumn() {
        return this.gapColumn;
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<Float> x() {
        return this.gapPercent;
    }

    /* JADX INFO: renamed from: x0, reason: from getter */
    public final UniversalContentDataDto getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Float getGapPercentColumn() {
        return this.gapPercentColumn;
    }

    /* JADX INFO: renamed from: y0, reason: from getter */
    public final String getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final Float getGapPercentRow() {
        return this.gapPercentRow;
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public final Boolean getWidthAuto() {
        return this.widthAuto;
    }

    public /* synthetic */ UniversalLayoutDataDto(int i, int i2, int i3, String str, String str2, UniversalContentDataDto universalContentDataDto, UniversalStyleDataDto universalStyleDataDto, List list, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Float f, Float f2, Float f3, String str13, Float f4, Boolean bool, List list2, Float f5, Float f6, Float f7, Float f8, List list3, Float f9, Float f10, Float f11, Float f12, String str14, List list4, Float f13, Float f14, Float f15, Float f16, List list5, Float f17, Float f18, Float f19, Float f20, String str15, List list6, Float f21, Float f22, Float f23, Float f24, List list7, Float f25, Float f26, Float f27, Float f28, List list8, Float f29, Float f30, Float f31, Float f32, List list9, Float f33, Float f34, List list10, Float f35, Float f36, String str16, String str17, Float f37, Boolean bool2, String str18, Float f38, Boolean bool3, String str19, Float f39, String str20, Float f40, String str21, Float f41, String str22, Float f42, Float f43, T0 t0) {
        if ((i & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i & 2) == 0) {
            this.type = null;
        } else {
            this.type = str2;
        }
        if ((i & 4) == 0) {
            this.value = null;
        } else {
            this.value = universalContentDataDto;
        }
        if ((i & 8) == 0) {
            this.style = null;
        } else {
            this.style = universalStyleDataDto;
        }
        if ((i & 16) == 0) {
            this.children = null;
        } else {
            this.children = list;
        }
        if ((i & 32) == 0) {
            this.direction = null;
        } else {
            this.direction = str3;
        }
        if ((i & 64) == 0) {
            this.flexDirection = null;
        } else {
            this.flexDirection = str4;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.justifyContent = null;
        } else {
            this.justifyContent = str5;
        }
        if ((i & 256) == 0) {
            this.alignContent = null;
        } else {
            this.alignContent = str6;
        }
        if ((i & 512) == 0) {
            this.alignItems = null;
        } else {
            this.alignItems = str7;
        }
        if ((i & 1024) == 0) {
            this.alignSelf = null;
        } else {
            this.alignSelf = str8;
        }
        if ((i & 2048) == 0) {
            this.positionType = null;
        } else {
            this.positionType = str9;
        }
        if ((i & 4096) == 0) {
            this.flexWrap = null;
        } else {
            this.flexWrap = str10;
        }
        if ((i & 8192) == 0) {
            this.overflow = null;
        } else {
            this.overflow = str11;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.display = null;
        } else {
            this.display = str12;
        }
        if ((i & Op.c.OPENLINK_ILLEGAL_BLIND) == 0) {
            this.flex = null;
        } else {
            this.flex = f;
        }
        if ((i & 65536) == 0) {
            this.flexGrow = null;
        } else {
            this.flexGrow = f2;
        }
        if ((i & 131072) == 0) {
            this.flexShrink = null;
        } else {
            this.flexShrink = f3;
        }
        if ((i & 262144) == 0) {
            this.flexBasis = null;
        } else {
            this.flexBasis = str13;
        }
        if ((i & 524288) == 0) {
            this.flexBasisPercent = null;
        } else {
            this.flexBasisPercent = f4;
        }
        if ((i & 1048576) == 0) {
            this.flexBasisAuto = null;
        } else {
            this.flexBasisAuto = bool;
        }
        if ((2097152 & i) == 0) {
            this.position = null;
        } else {
            this.position = list2;
        }
        if ((4194304 & i) == 0) {
            this.positionTop = null;
        } else {
            this.positionTop = f5;
        }
        if ((8388608 & i) == 0) {
            this.positionRight = null;
        } else {
            this.positionRight = f6;
        }
        if ((16777216 & i) == 0) {
            this.positionBottom = null;
        } else {
            this.positionBottom = f7;
        }
        if ((33554432 & i) == 0) {
            this.positionLeft = null;
        } else {
            this.positionLeft = f8;
        }
        if ((67108864 & i) == 0) {
            this.positionPercent = null;
        } else {
            this.positionPercent = list3;
        }
        if ((134217728 & i) == 0) {
            this.positionPercentTop = null;
        } else {
            this.positionPercentTop = f9;
        }
        if ((268435456 & i) == 0) {
            this.positionPercentRight = null;
        } else {
            this.positionPercentRight = f10;
        }
        if ((536870912 & i) == 0) {
            this.positionPercentBottom = null;
        } else {
            this.positionPercentBottom = f11;
        }
        if ((1073741824 & i) == 0) {
            this.positionPercentLeft = null;
        } else {
            this.positionPercentLeft = f12;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.positionAuto = null;
        } else {
            this.positionAuto = str14;
        }
        if ((i2 & 1) == 0) {
            this.margin = null;
        } else {
            this.margin = list4;
        }
        if ((i2 & 2) == 0) {
            this.marginTop = null;
        } else {
            this.marginTop = f13;
        }
        if ((i2 & 4) == 0) {
            this.marginRight = null;
        } else {
            this.marginRight = f14;
        }
        if ((i2 & 8) == 0) {
            this.marginBottom = null;
        } else {
            this.marginBottom = f15;
        }
        if ((i2 & 16) == 0) {
            this.marginLeft = null;
        } else {
            this.marginLeft = f16;
        }
        if ((i2 & 32) == 0) {
            this.marginPercent = null;
        } else {
            this.marginPercent = list5;
        }
        if ((i2 & 64) == 0) {
            this.marginPercentTop = null;
        } else {
            this.marginPercentTop = f17;
        }
        if ((i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.marginPercentRight = null;
        } else {
            this.marginPercentRight = f18;
        }
        if ((i2 & 256) == 0) {
            this.marginPercentBottom = null;
        } else {
            this.marginPercentBottom = f19;
        }
        if ((i2 & 512) == 0) {
            this.marginPercentLeft = null;
        } else {
            this.marginPercentLeft = f20;
        }
        if ((i2 & 1024) == 0) {
            this.marginAuto = null;
        } else {
            this.marginAuto = str15;
        }
        if ((i2 & 2048) == 0) {
            this.padding = null;
        } else {
            this.padding = list6;
        }
        if ((i2 & 4096) == 0) {
            this.paddingTop = null;
        } else {
            this.paddingTop = f21;
        }
        if ((i2 & 8192) == 0) {
            this.paddingRight = null;
        } else {
            this.paddingRight = f22;
        }
        if ((i2 & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.paddingBottom = null;
        } else {
            this.paddingBottom = f23;
        }
        if ((i2 & Op.c.OPENLINK_ILLEGAL_BLIND) == 0) {
            this.paddingLeft = null;
        } else {
            this.paddingLeft = f24;
        }
        if ((i2 & 65536) == 0) {
            this.paddingPercent = null;
        } else {
            this.paddingPercent = list7;
        }
        if ((i2 & 131072) == 0) {
            this.paddingPercentTop = null;
        } else {
            this.paddingPercentTop = f25;
        }
        if ((i2 & 262144) == 0) {
            this.paddingPercentRight = null;
        } else {
            this.paddingPercentRight = f26;
        }
        if ((i2 & 524288) == 0) {
            this.paddingPercentBottom = null;
        } else {
            this.paddingPercentBottom = f27;
        }
        if ((i2 & 1048576) == 0) {
            this.paddingPercentLeft = null;
        } else {
            this.paddingPercentLeft = f28;
        }
        if ((2097152 & i2) == 0) {
            this.border = null;
        } else {
            this.border = list8;
        }
        if ((4194304 & i2) == 0) {
            this.borderTop = null;
        } else {
            this.borderTop = f29;
        }
        if ((8388608 & i2) == 0) {
            this.borderRight = null;
        } else {
            this.borderRight = f30;
        }
        if ((16777216 & i2) == 0) {
            this.borderBottom = null;
        } else {
            this.borderBottom = f31;
        }
        if ((33554432 & i2) == 0) {
            this.borderLeft = null;
        } else {
            this.borderLeft = f32;
        }
        if ((67108864 & i2) == 0) {
            this.gap = null;
        } else {
            this.gap = list9;
        }
        if ((134217728 & i2) == 0) {
            this.gapColumn = null;
        } else {
            this.gapColumn = f33;
        }
        if ((268435456 & i2) == 0) {
            this.gapRow = null;
        } else {
            this.gapRow = f34;
        }
        if ((536870912 & i2) == 0) {
            this.gapPercent = null;
        } else {
            this.gapPercent = list10;
        }
        if ((1073741824 & i2) == 0) {
            this.gapPercentColumn = null;
        } else {
            this.gapPercentColumn = f35;
        }
        if ((Integer.MIN_VALUE & i2) == 0) {
            this.gapPercentRow = null;
        } else {
            this.gapPercentRow = f36;
        }
        if ((i3 & 1) == 0) {
            this.boxSizing = null;
        } else {
            this.boxSizing = str16;
        }
        if ((i3 & 2) == 0) {
            this.width = null;
        } else {
            this.width = str17;
        }
        if ((i3 & 4) == 0) {
            this.widthPercent = null;
        } else {
            this.widthPercent = f37;
        }
        if ((i3 & 8) == 0) {
            this.widthAuto = null;
        } else {
            this.widthAuto = bool2;
        }
        if ((i3 & 16) == 0) {
            this.height = null;
        } else {
            this.height = str18;
        }
        if ((i3 & 32) == 0) {
            this.heightPercent = null;
        } else {
            this.heightPercent = f38;
        }
        if ((i3 & 64) == 0) {
            this.heightAuto = null;
        } else {
            this.heightAuto = bool3;
        }
        if ((i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.minWidth = null;
        } else {
            this.minWidth = str19;
        }
        if ((i3 & 256) == 0) {
            this.minWidthPercent = null;
        } else {
            this.minWidthPercent = f39;
        }
        if ((i3 & 512) == 0) {
            this.minHeight = null;
        } else {
            this.minHeight = str20;
        }
        if ((i3 & 1024) == 0) {
            this.minHeightPercent = null;
        } else {
            this.minHeightPercent = f40;
        }
        if ((i3 & 2048) == 0) {
            this.maxWidth = null;
        } else {
            this.maxWidth = str21;
        }
        if ((i3 & 4096) == 0) {
            this.maxWidthPercent = null;
        } else {
            this.maxWidthPercent = f41;
        }
        if ((i3 & 8192) == 0) {
            this.maxHeight = null;
        } else {
            this.maxHeight = str22;
        }
        if ((i3 & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.maxHeightPercent = null;
        } else {
            this.maxHeightPercent = f42;
        }
        if ((i3 & Op.c.OPENLINK_ILLEGAL_BLIND) == 0) {
            this.aspectRatio = null;
        } else {
            this.aspectRatio = f43;
        }
    }

    public UniversalLayoutDataDto(String str, String str2, UniversalContentDataDto universalContentDataDto, UniversalStyleDataDto universalStyleDataDto, List<UniversalLayoutDataDto> list, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Float f, Float f2, Float f3, String str13, Float f4, Boolean bool, List<Float> list2, Float f5, Float f6, Float f7, Float f8, List<Float> list3, Float f9, Float f10, Float f11, Float f12, String str14, List<Float> list4, Float f13, Float f14, Float f15, Float f16, List<Float> list5, Float f17, Float f18, Float f19, Float f20, String str15, List<Float> list6, Float f21, Float f22, Float f23, Float f24, List<Float> list7, Float f25, Float f26, Float f27, Float f28, List<Float> list8, Float f29, Float f30, Float f31, Float f32, List<Float> list9, Float f33, Float f34, List<Float> list10, Float f35, Float f36, String str16, String str17, Float f37, Boolean bool2, String str18, Float f38, Boolean bool3, String str19, Float f39, String str20, Float f40, String str21, Float f41, String str22, Float f42, Float f43) {
        this.id = str;
        this.type = str2;
        this.value = universalContentDataDto;
        this.style = universalStyleDataDto;
        this.children = list;
        this.direction = str3;
        this.flexDirection = str4;
        this.justifyContent = str5;
        this.alignContent = str6;
        this.alignItems = str7;
        this.alignSelf = str8;
        this.positionType = str9;
        this.flexWrap = str10;
        this.overflow = str11;
        this.display = str12;
        this.flex = f;
        this.flexGrow = f2;
        this.flexShrink = f3;
        this.flexBasis = str13;
        this.flexBasisPercent = f4;
        this.flexBasisAuto = bool;
        this.position = list2;
        this.positionTop = f5;
        this.positionRight = f6;
        this.positionBottom = f7;
        this.positionLeft = f8;
        this.positionPercent = list3;
        this.positionPercentTop = f9;
        this.positionPercentRight = f10;
        this.positionPercentBottom = f11;
        this.positionPercentLeft = f12;
        this.positionAuto = str14;
        this.margin = list4;
        this.marginTop = f13;
        this.marginRight = f14;
        this.marginBottom = f15;
        this.marginLeft = f16;
        this.marginPercent = list5;
        this.marginPercentTop = f17;
        this.marginPercentRight = f18;
        this.marginPercentBottom = f19;
        this.marginPercentLeft = f20;
        this.marginAuto = str15;
        this.padding = list6;
        this.paddingTop = f21;
        this.paddingRight = f22;
        this.paddingBottom = f23;
        this.paddingLeft = f24;
        this.paddingPercent = list7;
        this.paddingPercentTop = f25;
        this.paddingPercentRight = f26;
        this.paddingPercentBottom = f27;
        this.paddingPercentLeft = f28;
        this.border = list8;
        this.borderTop = f29;
        this.borderRight = f30;
        this.borderBottom = f31;
        this.borderLeft = f32;
        this.gap = list9;
        this.gapColumn = f33;
        this.gapRow = f34;
        this.gapPercent = list10;
        this.gapPercentColumn = f35;
        this.gapPercentRow = f36;
        this.boxSizing = str16;
        this.width = str17;
        this.widthPercent = f37;
        this.widthAuto = bool2;
        this.height = str18;
        this.heightPercent = f38;
        this.heightAuto = bool3;
        this.minWidth = str19;
        this.minWidthPercent = f39;
        this.minHeight = str20;
        this.minHeightPercent = f40;
        this.maxWidth = str21;
        this.maxWidthPercent = f41;
        this.maxHeight = str22;
        this.maxHeightPercent = f42;
        this.aspectRatio = f43;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UniversalLayoutDataDto(String str, String str2, UniversalContentDataDto universalContentDataDto, UniversalStyleDataDto universalStyleDataDto, List list, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Float f, Float f2, Float f3, String str13, Float f4, Boolean bool, List list2, Float f5, Float f6, Float f7, Float f8, List list3, Float f9, Float f10, Float f11, Float f12, String str14, List list4, Float f13, Float f14, Float f15, Float f16, List list5, Float f17, Float f18, Float f19, Float f20, String str15, List list6, Float f21, Float f22, Float f23, Float f24, List list7, Float f25, Float f26, Float f27, Float f28, List list8, Float f29, Float f30, Float f31, Float f32, List list9, Float f33, Float f34, List list10, Float f35, Float f36, String str16, String str17, Float f37, Boolean bool2, String str18, Float f38, Boolean bool3, String str19, Float f39, String str20, Float f40, String str21, Float f41, String str22, Float f42, Float f43, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        String str23 = (i & 1) != 0 ? null : str;
        String str24 = (i & 2) != 0 ? null : str2;
        UniversalContentDataDto universalContentDataDto2 = (i & 4) != 0 ? null : universalContentDataDto;
        UniversalStyleDataDto universalStyleDataDto2 = (i & 8) != 0 ? null : universalStyleDataDto;
        List list11 = (i & 16) != 0 ? null : list;
        String str25 = (i & 32) != 0 ? null : str3;
        String str26 = (i & 64) != 0 ? null : str4;
        String str27 = (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str5;
        String str28 = (i & 256) != 0 ? null : str6;
        String str29 = (i & 512) != 0 ? null : str7;
        String str30 = (i & 1024) != 0 ? null : str8;
        String str31 = (i & 2048) != 0 ? null : str9;
        String str32 = (i & 4096) != 0 ? null : str10;
        String str33 = str23;
        String str34 = (i & 8192) != 0 ? null : str11;
        String str35 = (i & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : str12;
        Float f44 = (i & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : f;
        Float f45 = (i & 65536) != 0 ? null : f2;
        Float f46 = (i & 131072) != 0 ? null : f3;
        String str36 = (i & 262144) != 0 ? null : str13;
        Float f47 = (i & 524288) != 0 ? null : f4;
        Boolean bool4 = (i & 1048576) != 0 ? null : bool;
        List list12 = (i & 2097152) != 0 ? null : list2;
        Float f48 = (i & 4194304) != 0 ? null : f5;
        Float f49 = (i & 8388608) != 0 ? null : f6;
        Float f50 = (i & 16777216) != 0 ? null : f7;
        Float f51 = (i & 33554432) != 0 ? null : f8;
        List list13 = (i & 67108864) != 0 ? null : list3;
        Float f52 = (i & 134217728) != 0 ? null : f9;
        Float f53 = (i & Op.c.SECRET_CHAT_TYPE) != 0 ? null : f10;
        Float f54 = (i & 536870912) != 0 ? null : f11;
        Float f55 = (i & 1073741824) != 0 ? null : f12;
        String str37 = (i & Integer.MIN_VALUE) != 0 ? null : str14;
        this(str33, str24, universalContentDataDto2, universalStyleDataDto2, list11, str25, str26, str27, str28, str29, str30, str31, str32, str34, str35, f44, f45, f46, str36, f47, bool4, list12, f48, f49, f50, f51, list13, f52, f53, f54, f55, str37, (i2 & 1) != 0 ? null : list4, (i2 & 2) != 0 ? null : f13, (i2 & 4) != 0 ? null : f14, (i2 & 8) != 0 ? null : f15, (i2 & 16) != 0 ? null : f16, (i2 & 32) != 0 ? null : list5, (i2 & 64) != 0 ? null : f17, (i2 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : f18, (i2 & 256) != 0 ? null : f19, (i2 & 512) != 0 ? null : f20, (i2 & 1024) != 0 ? null : str15, (i2 & 2048) != 0 ? null : list6, (i2 & 4096) != 0 ? null : f21, (i2 & 8192) != 0 ? null : f22, (i2 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : f23, (i2 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : f24, (i2 & 65536) != 0 ? null : list7, (i2 & 131072) != 0 ? null : f25, (i2 & 262144) != 0 ? null : f26, (i2 & 524288) != 0 ? null : f27, (i2 & 1048576) != 0 ? null : f28, (i2 & 2097152) != 0 ? null : list8, (i2 & 4194304) != 0 ? null : f29, (i2 & 8388608) != 0 ? null : f30, (i2 & 16777216) != 0 ? null : f31, (i2 & 33554432) != 0 ? null : f32, (i2 & 67108864) != 0 ? null : list9, (i2 & 134217728) != 0 ? null : f33, (i2 & Op.c.SECRET_CHAT_TYPE) != 0 ? null : f34, (i2 & 536870912) != 0 ? null : list10, (i2 & 1073741824) != 0 ? null : f35, (i2 & Integer.MIN_VALUE) != 0 ? null : f36, (i3 & 1) != 0 ? null : str16, (i3 & 2) != 0 ? null : str17, (i3 & 4) != 0 ? null : f37, (i3 & 8) != 0 ? null : bool2, (i3 & 16) != 0 ? null : str18, (i3 & 32) != 0 ? null : f38, (i3 & 64) != 0 ? null : bool3, (i3 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str19, (i3 & 256) != 0 ? null : f39, (i3 & 512) != 0 ? null : str20, (i3 & 1024) != 0 ? null : f40, (i3 & 2048) != 0 ? null : str21, (i3 & 4096) != 0 ? null : f41, (i3 & 8192) != 0 ? null : str22, (i3 & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : f42, (i3 & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : f43);
    }
}
