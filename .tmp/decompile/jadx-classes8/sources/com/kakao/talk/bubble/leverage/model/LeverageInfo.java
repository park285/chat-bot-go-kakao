package com.kakao.talk.bubble.leverage.model;

import My0.o;
import Op.c;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import Ry0.r;
import com.kakao.talk.bubble.leverage.model.component.AlimtalkHeader;
import com.kakao.talk.bubble.leverage.model.component.Link;
import com.kakao.talk.bubble.leverage.model.component.Report;
import com.kakao.talk.bubble.leverage.model.component.ServiceSetting;
import com.kakao.talk.bubble.leverage.model.content.ListContent;
import iq.EnumC2825b;
import iy0.s;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElement;

/* JADX INFO: compiled from: LeverageInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0003\b¤\u0001\b\u0087\b\u0018\u0000 á\u00012\u00020\u0001:\u0003!á\u0001B«\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b,\u0010-B\u008b\u0003\b\u0010\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00100\u001a\u00020.\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010\"\u001a\u0004\u0018\u00010 \u0012\b\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010'\u001a\u0004\u0018\u00010&\u0012\b\u0010)\u001a\u0004\u0018\u00010(\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0012\u0012\b\u00101\u001a\u0004\u0018\u00010\u0002\u0012\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b,\u00104J\u000f\u00105\u001a\u00020\u0012H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0012H\u0002¢\u0006\u0004\b7\u00106J\u000f\u00108\u001a\u00020\u0012H\u0002¢\u0006\u0004\b8\u00106J'\u0010?\u001a\u00020>2\u0006\u00109\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0001¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\u0012¢\u0006\u0004\bA\u00106J\r\u0010B\u001a\u00020\u0012¢\u0006\u0004\bB\u00106J\r\u0010C\u001a\u00020\u0012¢\u0006\u0004\bC\u00106J\r\u0010D\u001a\u00020\u0012¢\u0006\u0004\bD\u00106J\r\u0010E\u001a\u00020\u0012¢\u0006\u0004\bE\u00106J\r\u0010F\u001a\u00020\u0012¢\u0006\u0004\bF\u00106J\r\u0010G\u001a\u00020\u0012¢\u0006\u0004\bG\u00106J\r\u0010H\u001a\u00020\u0012¢\u0006\u0004\bH\u00106J\r\u0010I\u001a\u00020\u0012¢\u0006\u0004\bI\u00106J\r\u0010J\u001a\u00020\u0012¢\u0006\u0004\bJ\u00106J\r\u0010K\u001a\u00020\u0012¢\u0006\u0004\bK\u00106J\r\u0010L\u001a\u00020\u0012¢\u0006\u0004\bL\u00106J\r\u0010M\u001a\u00020\u0012¢\u0006\u0004\bM\u00106J\r\u0010N\u001a\u00020\u0012¢\u0006\u0004\bN\u00106J\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u00106J\r\u0010P\u001a\u00020\u0012¢\u0006\u0004\bP\u00106J\r\u0010Q\u001a\u00020\u0012¢\u0006\u0004\bQ\u00106J\r\u0010R\u001a\u00020\u0012¢\u0006\u0004\bR\u00106J\r\u0010S\u001a\u00020\u0012¢\u0006\u0004\bS\u00106J\r\u0010T\u001a\u00020\u0012¢\u0006\u0004\bT\u00106J\u0015\u0010!\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b!\u0010UJ\r\u0010V\u001a\u00020\u0012¢\u0006\u0004\bV\u00106J\r\u0010W\u001a\u00020\u0012¢\u0006\u0004\bW\u00106J\r\u0010X\u001a\u00020\u0012¢\u0006\u0004\bX\u00106J\r\u0010Y\u001a\u00020\u0012¢\u0006\u0004\bY\u00106J\r\u0010Z\u001a\u00020\u0012¢\u0006\u0004\bZ\u00106J\u0010\u0010[\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b[\u0010\\J\u0010\u0010]\u001a\u00020.HÖ\u0001¢\u0006\u0004\b]\u0010^J\u001a\u0010`\u001a\u00020\u00122\b\u0010_\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b`\u0010aR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010b\u0012\u0004\bf\u0010g\u001a\u0004\bc\u0010\\\"\u0004\bd\u0010eR*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bh\u0010b\u0012\u0004\bk\u0010g\u001a\u0004\bi\u0010\\\"\u0004\bj\u0010eR*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bl\u0010b\u0012\u0004\bo\u0010g\u001a\u0004\bm\u0010\\\"\u0004\bn\u0010eR*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bp\u0010b\u0012\u0004\bs\u0010g\u001a\u0004\bq\u0010\\\"\u0004\br\u0010eR*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bt\u0010b\u0012\u0004\bw\u0010g\u001a\u0004\bu\u0010\\\"\u0004\bv\u0010eR*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bx\u0010b\u0012\u0004\b{\u0010g\u001a\u0004\by\u0010\\\"\u0004\bz\u0010eR*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bm\u0010b\u0012\u0004\b~\u0010g\u001a\u0004\b|\u0010\\\"\u0004\b}\u0010eR-\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\b\u007f\u0010b\u0012\u0005\b\u0082\u0001\u0010g\u001a\u0005\b\u0080\u0001\u0010\\\"\u0005\b\u0081\u0001\u0010eR1\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u0012\u0005\b\u0089\u0001\u0010g\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R.\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u008a\u0001\u0010b\u0012\u0005\b\u008d\u0001\u0010g\u001a\u0005\b\u008b\u0001\u0010\\\"\u0005\b\u008c\u0001\u0010eR,\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bi\u0010b\u0012\u0005\b\u008f\u0001\u0010g\u001a\u0004\bx\u0010\\\"\u0005\b\u008e\u0001\u0010eR.\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0090\u0001\u0010b\u0012\u0005\b\u0093\u0001\u0010g\u001a\u0005\b\u0091\u0001\u0010\\\"\u0005\b\u0092\u0001\u0010eR.\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0094\u0001\u0010b\u0012\u0005\b\u0097\u0001\u0010g\u001a\u0005\b\u0095\u0001\u0010\\\"\u0005\b\u0096\u0001\u0010eR.\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0080\u0001\u0010b\u0012\u0005\b\u009a\u0001\u0010g\u001a\u0005\b\u0098\u0001\u0010\\\"\u0005\b\u0099\u0001\u0010eR0\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\by\u0010\u009b\u0001\u0012\u0005\b \u0001\u0010g\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R1\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u0085\u0001\u0010\u009b\u0001\u0012\u0005\b£\u0001\u0010g\u001a\u0006\b¡\u0001\u0010\u009d\u0001\"\u0006\b¢\u0001\u0010\u009f\u0001R0\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b|\u0010\u009b\u0001\u0012\u0005\b¦\u0001\u0010g\u001a\u0006\b¤\u0001\u0010\u009d\u0001\"\u0006\b¥\u0001\u0010\u009f\u0001R.\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b§\u0001\u0010b\u0012\u0005\bª\u0001\u0010g\u001a\u0005\b¨\u0001\u0010\\\"\u0005\b©\u0001\u0010eR0\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bq\u0010\u009b\u0001\u0012\u0005\b\u00ad\u0001\u0010g\u001a\u0006\b«\u0001\u0010\u009d\u0001\"\u0006\b¬\u0001\u0010\u009f\u0001R/\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bc\u0010\u009b\u0001\u0012\u0005\b¯\u0001\u0010g\u001a\u0005\bp\u0010\u009d\u0001\"\u0006\b®\u0001\u0010\u009f\u0001R-\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bu\u0010b\u0012\u0005\b±\u0001\u0010g\u001a\u0005\b\u0090\u0001\u0010\\\"\u0005\b°\u0001\u0010eR0\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\"\u0010\u0084\u0001\u0012\u0005\b³\u0001\u0010g\u001a\u0006\b\u008a\u0001\u0010\u0086\u0001\"\u0006\b²\u0001\u0010\u0088\u0001R0\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bV\u0010´\u0001\u0012\u0005\b¸\u0001\u0010g\u001a\u0006\b§\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R0\u0010\u001d\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bF\u0010\u009b\u0001\u0012\u0005\b»\u0001\u0010g\u001a\u0006\b¹\u0001\u0010\u009d\u0001\"\u0006\bº\u0001\u0010\u009f\u0001R0\u0010\u001e\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bI\u0010\u009b\u0001\u0012\u0005\b¾\u0001\u0010g\u001a\u0006\b¼\u0001\u0010\u009d\u0001\"\u0006\b½\u0001\u0010\u009f\u0001R,\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bR\u0010b\u0012\u0005\bÀ\u0001\u0010g\u001a\u0004\b\u007f\u0010\\\"\u0005\b¿\u0001\u0010eR/\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bY\u0010Á\u0001\u0012\u0005\bÅ\u0001\u0010g\u001a\u0005\bh\u0010Â\u0001\"\u0006\bÃ\u0001\u0010Ä\u0001R0\u0010\"\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bE\u0010Á\u0001\u0012\u0005\bÈ\u0001\u0010g\u001a\u0006\bÆ\u0001\u0010Â\u0001\"\u0006\bÇ\u0001\u0010Ä\u0001R,\u0010#\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bK\u0010b\u0012\u0005\bÊ\u0001\u0010g\u001a\u0004\b\"\u0010\\\"\u0005\bÉ\u0001\u0010eR0\u0010$\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bL\u0010\u009b\u0001\u0012\u0005\bÍ\u0001\u0010g\u001a\u0006\bË\u0001\u0010\u009d\u0001\"\u0006\bÌ\u0001\u0010\u009f\u0001R0\u0010%\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b7\u0010\u009b\u0001\u0012\u0005\bÐ\u0001\u0010g\u001a\u0006\bÎ\u0001\u0010\u009d\u0001\"\u0006\bÏ\u0001\u0010\u009f\u0001R/\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bS\u0010Ñ\u0001\u0012\u0005\bÕ\u0001\u0010g\u001a\u0005\bl\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001R0\u0010)\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bQ\u0010Ö\u0001\u0012\u0005\bÚ\u0001\u0010g\u001a\u0006\b\u0094\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0014\n\u0004\bN\u0010b\u0012\u0005\bÜ\u0001\u0010g\u001a\u0005\bÛ\u0001\u0010\\R&\u0010+\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u0016\n\u0005\bD\u0010\u009b\u0001\u0012\u0005\bÞ\u0001\u0010g\u001a\u0006\bÝ\u0001\u0010\u009d\u0001R#\u00101\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b8\u0010b\u001a\u0004\bt\u0010\\\"\u0005\bß\u0001\u0010eR\u0015\u0010à\u0001\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\\¨\u0006â\u0001"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "", "", "subType", "message", "docId", "subDocId", "tagDocId", "serviceId", "serviceName", "serviceIcon", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "serviceLink", "LI", "clientVersion", "VI", "VW", "VM", "", "forwardable", "verified", "bigChatBubble", "wideType", "ad", "bt", "referrer", "link", "Lcom/kakao/talk/bubble/leverage/model/component/ServiceSetting;", "serviceSetting", "lock", "adult", "info", "Lkotlinx/serialization/json/JsonElement;", "a", "v", "vendor", "pc", "alm", "Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "almh", "Lcom/kakao/talk/bubble/leverage/model/component/Report;", "report", "installUrlParam", "softWarning", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/ServiceSetting;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;Lcom/kakao/talk/bubble/leverage/model/component/Report;Ljava/lang/String;Ljava/lang/Boolean;)V", "", "seen0", "seen1", "carouselType", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/Link;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/ServiceSetting;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lkotlinx/serialization/json/JsonElement;Lkotlinx/serialization/json/JsonElement;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;Lcom/kakao/talk/bubble/leverage/model/component/Report;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;LQy0/T0;)V", "N", "()Z", "E", "J", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a0", "(Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "T", "W", "S", "I", "B", "x", "M", "Z", "y", "V", "C", "D", "O", "H", "L", "P", "G", "z", "F", "R", "(Ljava/lang/String;)Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "w", "K", "Q", "A", "U", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "t", "Y", "(Ljava/lang/String;)V", "getSubType$annotations", "()V", "b", "k", "setMessage", "getMessage$annotations", "c", "g", "setDocId", "getDocId$annotations", "d", "s", "setSubDocId", "getSubDocId$annotations", "e", "u", "setTagDocId", "getTagDocId$annotations", "f", "o", "setServiceId", "getServiceId$annotations", "q", "setServiceName", "getServiceName$annotations", "h", "n", "setServiceIcon", "getServiceIcon$annotations", "i", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "p", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setServiceLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getServiceLink$annotations", "j", "getLI", "setLI", "getLI$annotations", "setClientVersion", "getClientVersion$annotations", "l", "getVI", "setVI", "getVI$annotations", "m", "getVW", "setVW", "getVW$annotations", "getVM", "setVM", "getVM$annotations", "Ljava/lang/Boolean;", "getForwardable", "()Ljava/lang/Boolean;", "setForwardable", "(Ljava/lang/Boolean;)V", "getForwardable$annotations", "getVerified", "setVerified", "getVerified$annotations", "getBigChatBubble", "setBigChatBubble", "getBigChatBubble$annotations", "r", "getWideType", "setWideType", "getWideType$annotations", "getAd", "setAd", "getAd$annotations", "setBt", "getBt$annotations", "setReferrer", "getReferrer$annotations", "setLink", "getLink$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/ServiceSetting;", "()Lcom/kakao/talk/bubble/leverage/model/component/ServiceSetting;", "setServiceSetting", "(Lcom/kakao/talk/bubble/leverage/model/component/ServiceSetting;)V", "getServiceSetting$annotations", "getLock", "setLock", "getLock$annotations", "getAdult", "setAdult", "getAdult$annotations", "setInfo", "getInfo$annotations", "Lkotlinx/serialization/json/JsonElement;", "()Lkotlinx/serialization/json/JsonElement;", "setA", "(Lkotlinx/serialization/json/JsonElement;)V", "getA$annotations", "getV", "setV", "getV$annotations", "setVendor", "getVendor$annotations", "getPc", "setPc", "getPc$annotations", "getAlm", "setAlm", "getAlm$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "()Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "setAlmh", "(Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;)V", "getAlmh$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Report;", "()Lcom/kakao/talk/bubble/leverage/model/component/Report;", "setReport", "(Lcom/kakao/talk/bubble/leverage/model/component/Report;)V", "getReport$annotations", "getInstallUrlParam", "getInstallUrlParam$annotations", "getSoftWarning", "getSoftWarning$annotations", "X", "installUrl", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LeverageInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int K = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public JsonElement a;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public JsonElement v;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public String vendor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public Boolean pc;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public Boolean alm;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public AlimtalkHeader almh;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public Report report;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public final String installUrlParam;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    public final Boolean softWarning;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public String carouselType;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String subType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String docId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String subDocId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String tagDocId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String serviceId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String serviceName;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public String serviceIcon;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Link serviceLink;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String LI;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String clientVersion;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public String VI;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public String VW;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public String VM;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public Boolean forwardable;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public Boolean verified;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public Boolean bigChatBubble;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public String wideType;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public Boolean ad;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public Boolean bt;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public String referrer;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public ServiceSetting serviceSetting;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public Boolean lock;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public Boolean adult;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public String info;

    /* JADX INFO: compiled from: LeverageInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/LeverageInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/LeverageInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<LeverageInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: LeverageInfo.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Rm.a.values().length];
            try {
                iArr[Rm.a.MELONMUSIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Rm.a.MELONLIST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Rm.a.TALKMUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public LeverageInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 7, null);
    }

    @JvmStatic
    public static final /* synthetic */ void a0(LeverageInfo self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.subType != null) {
            output.z(serialDesc, 0, Y0.a, self.subType);
        }
        if (output.o(serialDesc, 1) || self.message != null) {
            output.z(serialDesc, 1, Y0.a, self.message);
        }
        if (output.o(serialDesc, 2) || self.docId != null) {
            output.z(serialDesc, 2, Y0.a, self.docId);
        }
        if (output.o(serialDesc, 3) || self.subDocId != null) {
            output.z(serialDesc, 3, Y0.a, self.subDocId);
        }
        if (output.o(serialDesc, 4) || self.tagDocId != null) {
            output.z(serialDesc, 4, Y0.a, self.tagDocId);
        }
        if (output.o(serialDesc, 5) || self.serviceId != null) {
            output.z(serialDesc, 5, Y0.a, self.serviceId);
        }
        if (output.o(serialDesc, 6) || self.serviceName != null) {
            output.z(serialDesc, 6, Y0.a, self.serviceName);
        }
        if (output.o(serialDesc, 7) || self.serviceIcon != null) {
            output.z(serialDesc, 7, Y0.a, self.serviceIcon);
        }
        if (output.o(serialDesc, 8) || self.serviceLink != null) {
            output.z(serialDesc, 8, Link.a.a, self.serviceLink);
        }
        if (output.o(serialDesc, 9) || self.LI != null) {
            output.z(serialDesc, 9, Y0.a, self.LI);
        }
        if (output.o(serialDesc, 10) || self.clientVersion != null) {
            output.z(serialDesc, 10, Y0.a, self.clientVersion);
        }
        if (output.o(serialDesc, 11) || self.VI != null) {
            output.z(serialDesc, 11, Y0.a, self.VI);
        }
        if (output.o(serialDesc, 12) || self.VW != null) {
            output.z(serialDesc, 12, Y0.a, self.VW);
        }
        if (output.o(serialDesc, 13) || self.VM != null) {
            output.z(serialDesc, 13, Y0.a, self.VM);
        }
        if (output.o(serialDesc, 14) || self.forwardable != null) {
            output.z(serialDesc, 14, i.a, self.forwardable);
        }
        if (output.o(serialDesc, 15) || self.verified != null) {
            output.z(serialDesc, 15, i.a, self.verified);
        }
        if (output.o(serialDesc, 16) || self.bigChatBubble != null) {
            output.z(serialDesc, 16, i.a, self.bigChatBubble);
        }
        if (output.o(serialDesc, 17) || self.wideType != null) {
            output.z(serialDesc, 17, Y0.a, self.wideType);
        }
        if (output.o(serialDesc, 18) || self.ad != null) {
            output.z(serialDesc, 18, i.a, self.ad);
        }
        if (output.o(serialDesc, 19) || self.bt != null) {
            output.z(serialDesc, 19, i.a, self.bt);
        }
        if (output.o(serialDesc, 20) || self.referrer != null) {
            output.z(serialDesc, 20, Y0.a, self.referrer);
        }
        if (output.o(serialDesc, 21) || self.link != null) {
            output.z(serialDesc, 21, Link.a.a, self.link);
        }
        if (output.o(serialDesc, 22) || self.serviceSetting != null) {
            output.z(serialDesc, 22, ServiceSetting.a.a, self.serviceSetting);
        }
        if (output.o(serialDesc, 23) || self.lock != null) {
            output.z(serialDesc, 23, i.a, self.lock);
        }
        if (output.o(serialDesc, 24) || self.adult != null) {
            output.z(serialDesc, 24, i.a, self.adult);
        }
        if (output.o(serialDesc, 25) || self.info != null) {
            output.z(serialDesc, 25, Y0.a, self.info);
        }
        if (output.o(serialDesc, 26) || self.a != null) {
            output.z(serialDesc, 26, r.a, self.a);
        }
        if (output.o(serialDesc, 27) || self.v != null) {
            output.z(serialDesc, 27, r.a, self.v);
        }
        if (output.o(serialDesc, 28) || self.vendor != null) {
            output.z(serialDesc, 28, Y0.a, self.vendor);
        }
        if (output.o(serialDesc, 29) || self.pc != null) {
            output.z(serialDesc, 29, i.a, self.pc);
        }
        if (output.o(serialDesc, 30) || self.alm != null) {
            output.z(serialDesc, 30, i.a, self.alm);
        }
        if (output.o(serialDesc, 31) || self.almh != null) {
            output.z(serialDesc, 31, AlimtalkHeader.a.a, self.almh);
        }
        if (output.o(serialDesc, 32) || self.report != null) {
            output.z(serialDesc, 32, Report.a.a, self.report);
        }
        if (output.o(serialDesc, 33) || self.installUrlParam != null) {
            output.z(serialDesc, 33, Y0.a, self.installUrlParam);
        }
        if (output.o(serialDesc, 34) || self.softWarning != null) {
            output.z(serialDesc, 34, i.a, self.softWarning);
        }
        if (!output.o(serialDesc, 35) && Intrinsics.e(self.carouselType, "")) {
            return;
        }
        output.n(serialDesc, 35, self.carouselType);
    }

    public final boolean A() {
        return Intrinsics.e(this.alm, Boolean.TRUE) || Intrinsics.e(this.serviceId, "plusfriend_alimtalk") || Intrinsics.e(this.serviceId, "inhouse_alimtalk");
    }

    public final boolean B() {
        if (V()) {
            return false;
        }
        return Intrinsics.e(this.bt, Boolean.TRUE);
    }

    public final boolean C() {
        return s.J(this.subType, "carousel", true);
    }

    public final boolean D() {
        return !StringsKt__StringsKt.z0(this.carouselType);
    }

    public final boolean E() {
        return Rm.a.INSTANCE.d(this) == Rm.a.COVER_AGE;
    }

    public final boolean F() {
        return N() || E() || J();
    }

    public final boolean G() {
        Rm.a aVarD = Rm.a.INSTANCE.d(this);
        return aVarD == Rm.a.UPDATE || aVarD == Rm.a.OMIT || aVarD == Rm.a.ILLEGAL;
    }

    public final boolean H() {
        return Rm.a.INSTANCE.d(this) == Rm.a.FEED;
    }

    public final boolean I() {
        if (V()) {
            return false;
        }
        Boolean bool = this.forwardable;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean J() {
        Rm.a aVarD = Rm.a.INSTANCE.d(this);
        return aVarD == Rm.a.HIDDEN || aVarD == Rm.a.ALIM_TALK_HIDDEN || aVarD == Rm.a.ALIM_TALK_HIDDEN_APPROVAL;
    }

    public final boolean K() {
        String str = this.serviceId;
        return (str == null || StringsKt__StringsKt.z0(str) || !StringsKt__StringsKt.f0(str, "plusfriend_ad", false, 2, (Object) null)) ? false : true;
    }

    public final boolean L() {
        return Rm.a.INSTANCE.d(this) == Rm.a.LIST;
    }

    public final boolean M() {
        return Intrinsics.e(this.lock, Boolean.TRUE);
    }

    public final boolean N() {
        return Rm.a.INSTANCE.d(this) == Rm.a.LOCK;
    }

    public final boolean O() {
        int i = b.a[Rm.a.INSTANCE.d(this).ordinal()];
        return i == 1 || i == 2 || i == 3;
    }

    public final boolean P() {
        return Rm.a.INSTANCE.d(this) == Rm.a.NOTI;
    }

    public final boolean Q() {
        return !Intrinsics.e(this.pc, Boolean.FALSE);
    }

    public final boolean R() {
        return Intrinsics.e(this.serviceId, "sharp");
    }

    public final boolean S() {
        if (V()) {
            return false;
        }
        return ListContent.WIDE_TYPE.INSTANCE.a(this.wideType);
    }

    public final boolean T() {
        String str;
        String str2;
        String str3;
        String str4 = this.subType;
        return (str4 == null || StringsKt__StringsKt.z0(str4) || (str = this.message) == null || StringsKt__StringsKt.z0(str) || (str2 = this.serviceId) == null || StringsKt__StringsKt.z0(str2) || (str3 = this.docId) == null || StringsKt__StringsKt.z0(str3)) ? false : true;
    }

    public final boolean U() {
        return A() || Intrinsics.e(this.bt, Boolean.TRUE) || Intrinsics.e(this.serviceId, "plusfriend_direct") || Intrinsics.e(this.serviceId, "plusfriend_addchmsgweb") || Intrinsics.e(this.serviceId, "plusfriend_addchmsgapp");
    }

    public final boolean V() {
        Boolean bool = this.verified;
        Boolean bool2 = Boolean.TRUE;
        return Intrinsics.e(bool, bool2) || Intrinsics.e(this.alm, bool2);
    }

    public final boolean W() {
        if (V()) {
            return false;
        }
        return Intrinsics.e(this.bigChatBubble, Boolean.TRUE);
    }

    public final void X(String str) {
        Intrinsics.j(str, "<set-?>");
        this.carouselType = str;
    }

    public final void Y(String str) {
        this.subType = str;
    }

    public final boolean Z() {
        return Intrinsics.e(this.softWarning, Boolean.TRUE);
    }

    public final LeverageInfo a(String subType) {
        Intrinsics.j(subType, "subType");
        String str = this.message;
        String str2 = this.serviceId;
        String str3 = null;
        String str4 = null;
        Link link = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        Boolean bool = null;
        Boolean bool2 = null;
        String str9 = null;
        Boolean bool3 = null;
        ServiceSetting serviceSetting = null;
        Boolean bool4 = null;
        Boolean bool5 = null;
        String str10 = null;
        JsonElement jsonElement = null;
        JsonElement jsonElement2 = null;
        Boolean bool6 = null;
        Boolean bool7 = null;
        AlimtalkHeader alimtalkHeader = null;
        Report report = null;
        LeverageInfo leverageInfo = new LeverageInfo(subType, str, this.docId, this.subDocId, this.tagDocId, str2, str3, str4, link, str5, this.clientVersion, str6, str7, str8, this.forwardable, bool, bool2, str9, this.ad, bool3, this.referrer, this.link, serviceSetting, bool4, bool5, str10, jsonElement, jsonElement2, this.vendor, bool6, bool7, alimtalkHeader, report, i(), this.softWarning, -271860800, 1, null);
        leverageInfo.carouselType = this.carouselType;
        return leverageInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final JsonElement getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final AlimtalkHeader getAlmh() {
        return this.almh;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getBt() {
        return this.bt;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getCarouselType() {
        return this.carouselType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LeverageInfo)) {
            return false;
        }
        LeverageInfo leverageInfo = (LeverageInfo) other;
        return Intrinsics.e(this.subType, leverageInfo.subType) && Intrinsics.e(this.message, leverageInfo.message) && Intrinsics.e(this.docId, leverageInfo.docId) && Intrinsics.e(this.subDocId, leverageInfo.subDocId) && Intrinsics.e(this.tagDocId, leverageInfo.tagDocId) && Intrinsics.e(this.serviceId, leverageInfo.serviceId) && Intrinsics.e(this.serviceName, leverageInfo.serviceName) && Intrinsics.e(this.serviceIcon, leverageInfo.serviceIcon) && Intrinsics.e(this.serviceLink, leverageInfo.serviceLink) && Intrinsics.e(this.LI, leverageInfo.LI) && Intrinsics.e(this.clientVersion, leverageInfo.clientVersion) && Intrinsics.e(this.VI, leverageInfo.VI) && Intrinsics.e(this.VW, leverageInfo.VW) && Intrinsics.e(this.VM, leverageInfo.VM) && Intrinsics.e(this.forwardable, leverageInfo.forwardable) && Intrinsics.e(this.verified, leverageInfo.verified) && Intrinsics.e(this.bigChatBubble, leverageInfo.bigChatBubble) && Intrinsics.e(this.wideType, leverageInfo.wideType) && Intrinsics.e(this.ad, leverageInfo.ad) && Intrinsics.e(this.bt, leverageInfo.bt) && Intrinsics.e(this.referrer, leverageInfo.referrer) && Intrinsics.e(this.link, leverageInfo.link) && Intrinsics.e(this.serviceSetting, leverageInfo.serviceSetting) && Intrinsics.e(this.lock, leverageInfo.lock) && Intrinsics.e(this.adult, leverageInfo.adult) && Intrinsics.e(this.info, leverageInfo.info) && Intrinsics.e(this.a, leverageInfo.a) && Intrinsics.e(this.v, leverageInfo.v) && Intrinsics.e(this.vendor, leverageInfo.vendor) && Intrinsics.e(this.pc, leverageInfo.pc) && Intrinsics.e(this.alm, leverageInfo.alm) && Intrinsics.e(this.almh, leverageInfo.almh) && Intrinsics.e(this.report, leverageInfo.report) && Intrinsics.e(this.installUrlParam, leverageInfo.installUrlParam) && Intrinsics.e(this.softWarning, leverageInfo.softWarning);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    public int hashCode() {
        String str = this.subType;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.docId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subDocId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tagDocId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.serviceId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.serviceName;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.serviceIcon;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Link link = this.serviceLink;
        int iHashCode9 = (iHashCode8 + (link == null ? 0 : link.hashCode())) * 31;
        String str9 = this.LI;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.clientVersion;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.VI;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.VW;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.VM;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Boolean bool = this.forwardable;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.verified;
        int iHashCode16 = (iHashCode15 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.bigChatBubble;
        int iHashCode17 = (iHashCode16 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str14 = this.wideType;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Boolean bool4 = this.ad;
        int iHashCode19 = (iHashCode18 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.bt;
        int iHashCode20 = (iHashCode19 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str15 = this.referrer;
        int iHashCode21 = (iHashCode20 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Link link2 = this.link;
        int iHashCode22 = (iHashCode21 + (link2 == null ? 0 : link2.hashCode())) * 31;
        ServiceSetting serviceSetting = this.serviceSetting;
        int iHashCode23 = (iHashCode22 + (serviceSetting == null ? 0 : serviceSetting.hashCode())) * 31;
        Boolean bool6 = this.lock;
        int iHashCode24 = (iHashCode23 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.adult;
        int iHashCode25 = (iHashCode24 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        String str16 = this.info;
        int iHashCode26 = (iHashCode25 + (str16 == null ? 0 : str16.hashCode())) * 31;
        JsonElement jsonElement = this.a;
        int iHashCode27 = (iHashCode26 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        JsonElement jsonElement2 = this.v;
        int iHashCode28 = (iHashCode27 + (jsonElement2 == null ? 0 : jsonElement2.hashCode())) * 31;
        String str17 = this.vendor;
        int iHashCode29 = (iHashCode28 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool8 = this.pc;
        int iHashCode30 = (iHashCode29 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Boolean bool9 = this.alm;
        int iHashCode31 = (iHashCode30 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        AlimtalkHeader alimtalkHeader = this.almh;
        int iHashCode32 = (iHashCode31 + (alimtalkHeader == null ? 0 : alimtalkHeader.hashCode())) * 31;
        Report report = this.report;
        int iHashCode33 = (iHashCode32 + (report == null ? 0 : report.hashCode())) * 31;
        String str18 = this.installUrlParam;
        int iHashCode34 = (iHashCode33 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Boolean bool10 = this.softWarning;
        return iHashCode34 + (bool10 != null ? bool10.hashCode() : 0);
    }

    public final String i() {
        Link link = this.link;
        if (link != null) {
            String la = link.getLa();
            String la2 = (la == null || StringsKt__StringsKt.z0(la)) ? this.installUrlParam : link.getLa();
            if (la2 != null) {
                return la2;
            }
        }
        return this.installUrlParam;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getReferrer() {
        return this.referrer;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Report getReport() {
        return this.report;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getServiceIcon() {
        return this.serviceIcon;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Link getServiceLink() {
        return this.serviceLink;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getServiceName() {
        return this.serviceName;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final ServiceSetting getServiceSetting() {
        return this.serviceSetting;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getSubDocId() {
        return this.subDocId;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getSubType() {
        return this.subType;
    }

    public String toString() {
        return "LeverageInfo(subType=" + this.subType + ", message=" + this.message + ", docId=" + this.docId + ", subDocId=" + this.subDocId + ", tagDocId=" + this.tagDocId + ", serviceId=" + this.serviceId + ", serviceName=" + this.serviceName + ", serviceIcon=" + this.serviceIcon + ", serviceLink=" + this.serviceLink + ", LI=" + this.LI + ", clientVersion=" + this.clientVersion + ", VI=" + this.VI + ", VW=" + this.VW + ", VM=" + this.VM + ", forwardable=" + this.forwardable + ", verified=" + this.verified + ", bigChatBubble=" + this.bigChatBubble + ", wideType=" + this.wideType + ", ad=" + this.ad + ", bt=" + this.bt + ", referrer=" + this.referrer + ", link=" + this.link + ", serviceSetting=" + this.serviceSetting + ", lock=" + this.lock + ", adult=" + this.adult + ", info=" + this.info + ", a=" + this.a + ", v=" + this.v + ", vendor=" + this.vendor + ", pc=" + this.pc + ", alm=" + this.alm + ", almh=" + this.almh + ", report=" + this.report + ", installUrlParam=" + this.installUrlParam + ", softWarning=" + this.softWarning + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getTagDocId() {
        return this.tagDocId;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    public final boolean w() {
        String str = this.message;
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            return true;
        }
        Link link = this.link;
        return link != null ? link.isValid() : false;
    }

    public final boolean x() {
        if (V()) {
            return false;
        }
        Boolean bool = this.bt;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.e(bool, bool2)) {
            return false;
        }
        return Intrinsics.e(this.ad, bool2);
    }

    public final boolean y() {
        return Intrinsics.e(this.adult, Boolean.TRUE);
    }

    public final boolean z() {
        return y() && E();
    }

    public /* synthetic */ LeverageInfo(int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Link link, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, Boolean bool3, String str14, Boolean bool4, Boolean bool5, String str15, Link link2, ServiceSetting serviceSetting, Boolean bool6, Boolean bool7, String str16, JsonElement jsonElement, JsonElement jsonElement2, String str17, Boolean bool8, Boolean bool9, AlimtalkHeader alimtalkHeader, Report report, String str18, Boolean bool10, String str19, T0 t0) {
        if ((i & 1) == 0) {
            this.subType = null;
        } else {
            this.subType = str;
        }
        if ((i & 2) == 0) {
            this.message = null;
        } else {
            this.message = str2;
        }
        if ((i & 4) == 0) {
            this.docId = null;
        } else {
            this.docId = str3;
        }
        if ((i & 8) == 0) {
            this.subDocId = null;
        } else {
            this.subDocId = str4;
        }
        if ((i & 16) == 0) {
            this.tagDocId = null;
        } else {
            this.tagDocId = str5;
        }
        if ((i & 32) == 0) {
            this.serviceId = null;
        } else {
            this.serviceId = str6;
        }
        if ((i & 64) == 0) {
            this.serviceName = null;
        } else {
            this.serviceName = str7;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.serviceIcon = null;
        } else {
            this.serviceIcon = str8;
        }
        if ((i & 256) == 0) {
            this.serviceLink = null;
        } else {
            this.serviceLink = link;
        }
        if ((i & 512) == 0) {
            this.LI = null;
        } else {
            this.LI = str9;
        }
        if ((i & 1024) == 0) {
            this.clientVersion = null;
        } else {
            this.clientVersion = str10;
        }
        if ((i & 2048) == 0) {
            this.VI = null;
        } else {
            this.VI = str11;
        }
        if ((i & 4096) == 0) {
            this.VW = null;
        } else {
            this.VW = str12;
        }
        if ((i & 8192) == 0) {
            this.VM = null;
        } else {
            this.VM = str13;
        }
        if ((i & c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.forwardable = null;
        } else {
            this.forwardable = bool;
        }
        if ((32768 & i) == 0) {
            this.verified = null;
        } else {
            this.verified = bool2;
        }
        if ((65536 & i) == 0) {
            this.bigChatBubble = null;
        } else {
            this.bigChatBubble = bool3;
        }
        if ((131072 & i) == 0) {
            this.wideType = null;
        } else {
            this.wideType = str14;
        }
        if ((262144 & i) == 0) {
            this.ad = null;
        } else {
            this.ad = bool4;
        }
        if ((524288 & i) == 0) {
            this.bt = null;
        } else {
            this.bt = bool5;
        }
        if ((1048576 & i) == 0) {
            this.referrer = null;
        } else {
            this.referrer = str15;
        }
        if ((2097152 & i) == 0) {
            this.link = null;
        } else {
            this.link = link2;
        }
        if ((4194304 & i) == 0) {
            this.serviceSetting = null;
        } else {
            this.serviceSetting = serviceSetting;
        }
        if ((8388608 & i) == 0) {
            this.lock = null;
        } else {
            this.lock = bool6;
        }
        if ((16777216 & i) == 0) {
            this.adult = null;
        } else {
            this.adult = bool7;
        }
        if ((33554432 & i) == 0) {
            this.info = null;
        } else {
            this.info = str16;
        }
        if ((67108864 & i) == 0) {
            this.a = null;
        } else {
            this.a = jsonElement;
        }
        if ((134217728 & i) == 0) {
            this.v = null;
        } else {
            this.v = jsonElement2;
        }
        if ((268435456 & i) == 0) {
            this.vendor = null;
        } else {
            this.vendor = str17;
        }
        if ((536870912 & i) == 0) {
            this.pc = null;
        } else {
            this.pc = bool8;
        }
        if ((1073741824 & i) == 0) {
            this.alm = null;
        } else {
            this.alm = bool9;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.almh = null;
        } else {
            this.almh = alimtalkHeader;
        }
        if ((i2 & 1) == 0) {
            this.report = null;
        } else {
            this.report = report;
        }
        if ((i2 & 2) == 0) {
            this.installUrlParam = null;
        } else {
            this.installUrlParam = str18;
        }
        if ((i2 & 4) == 0) {
            this.softWarning = null;
        } else {
            this.softWarning = bool10;
        }
        this.carouselType = (i2 & 8) == 0 ? "" : str19;
    }

    public LeverageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Link link, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, Boolean bool3, String str14, Boolean bool4, Boolean bool5, String str15, Link link2, ServiceSetting serviceSetting, Boolean bool6, Boolean bool7, String str16, JsonElement jsonElement, JsonElement jsonElement2, String str17, Boolean bool8, Boolean bool9, AlimtalkHeader alimtalkHeader, Report report, String str18, Boolean bool10) {
        this.subType = str;
        this.message = str2;
        this.docId = str3;
        this.subDocId = str4;
        this.tagDocId = str5;
        this.serviceId = str6;
        this.serviceName = str7;
        this.serviceIcon = str8;
        this.serviceLink = link;
        this.LI = str9;
        this.clientVersion = str10;
        this.VI = str11;
        this.VW = str12;
        this.VM = str13;
        this.forwardable = bool;
        this.verified = bool2;
        this.bigChatBubble = bool3;
        this.wideType = str14;
        this.ad = bool4;
        this.bt = bool5;
        this.referrer = str15;
        this.link = link2;
        this.serviceSetting = serviceSetting;
        this.lock = bool6;
        this.adult = bool7;
        this.info = str16;
        this.a = jsonElement;
        this.v = jsonElement2;
        this.vendor = str17;
        this.pc = bool8;
        this.alm = bool9;
        this.almh = alimtalkHeader;
        this.report = report;
        this.installUrlParam = str18;
        this.softWarning = bool10;
        this.carouselType = "";
    }

    public /* synthetic */ LeverageInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Link link, String str9, String str10, String str11, String str12, String str13, Boolean bool, Boolean bool2, Boolean bool3, String str14, Boolean bool4, Boolean bool5, String str15, Link link2, ServiceSetting serviceSetting, Boolean bool6, Boolean bool7, String str16, JsonElement jsonElement, JsonElement jsonElement2, String str17, Boolean bool8, Boolean bool9, AlimtalkHeader alimtalkHeader, Report report, String str18, Boolean bool10, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str8, (i & 256) != 0 ? null : link, (i & 512) != 0 ? null : str9, (i & 1024) != 0 ? null : str10, (i & 2048) != 0 ? null : str11, (i & 4096) != 0 ? null : str12, (i & 8192) != 0 ? null : str13, (i & c.DELETED_ALL_CHAT_TYPE) != 0 ? null : bool, (i & c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : bool2, (i & 65536) != 0 ? null : bool3, (i & 131072) != 0 ? null : str14, (i & 262144) != 0 ? null : bool4, (i & 524288) != 0 ? null : bool5, (i & 1048576) != 0 ? null : str15, (i & 2097152) != 0 ? null : link2, (i & 4194304) != 0 ? null : serviceSetting, (i & 8388608) != 0 ? null : bool6, (i & 16777216) != 0 ? null : bool7, (i & 33554432) != 0 ? null : str16, (i & 67108864) != 0 ? null : jsonElement, (i & 134217728) != 0 ? null : jsonElement2, (i & c.SECRET_CHAT_TYPE) != 0 ? null : str17, (i & 536870912) != 0 ? null : bool8, (i & 1073741824) != 0 ? null : bool9, (i & Integer.MIN_VALUE) != 0 ? null : alimtalkHeader, (i2 & 1) != 0 ? null : report, (i2 & 2) != 0 ? null : str18, (i2 & 4) != 0 ? null : bool10);
    }
}
