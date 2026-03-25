package com.kakao.talk.bubble.sharp.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Ry0.F;
import Ry0.r;
import com.kakao.talk.core.loco.model.proto.LocoGetConf;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonPrimitive;
import r50.j;

/* JADX INFO: compiled from: SearchResultBody.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0003\b\u008c\u0001\b\u0087\b\u0018\u0000 Ï\u00012\u00020\u0001:\u0015Ð\u0001Ñ\u0001Ò\u0001Ó\u0001Ô\u0001Õ\u0001Ö\u0001×\u0001Ø\u0001HÏ\u0001B¿\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0006\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102B\u009b\u0003\b\u0010\u0012\u0006\u00104\u001a\u000203\u0012\u0006\u00105\u001a\u000203\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0006\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0006\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0006\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010!\u001a\u0004\u0018\u00010 \u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0006\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010(\u001a\u0004\u0018\u00010'\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010.\u001a\u0004\u0018\u00010-\u0012\b\u00100\u001a\u0004\u0018\u00010/\u0012\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b1\u00108J'\u0010?\u001a\u00020>2\u0006\u00109\u001a\u00020\u00002\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<H\u0001¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u000203¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u000203¢\u0006\u0004\bC\u0010BJ\r\u0010D\u001a\u000203¢\u0006\u0004\bD\u0010BJ\r\u0010F\u001a\u00020E¢\u0006\u0004\bF\u0010GJ\u0011\u0010H\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\bH\u0010IJ\u0011\u0010J\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\bJ\u0010IJ\u0010\u0010K\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bK\u0010IJ\u0010\u0010L\u001a\u000203HÖ\u0001¢\u0006\u0004\bL\u0010BJ\u001a\u0010O\u001a\u00020E2\b\u0010N\u001a\u0004\u0018\u00010MHÖ\u0003¢\u0006\u0004\bO\u0010PR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bH\u0010Q\u0012\u0004\bU\u0010V\u001a\u0004\bR\u0010I\"\u0004\bS\u0010TR*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bJ\u0010Q\u0012\u0004\bY\u0010V\u001a\u0004\bW\u0010I\"\u0004\bX\u0010TR(\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bZ\u0010Q\u0012\u0004\b]\u0010V\u001a\u0004\b[\u0010I\"\u0004\b\\\u0010TR0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b^\u0010_\u0012\u0004\bd\u0010V\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\be\u0010Q\u0012\u0004\bh\u0010V\u001a\u0004\bf\u0010I\"\u0004\bg\u0010TR0\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bi\u0010_\u0012\u0004\bl\u0010V\u001a\u0004\bj\u0010a\"\u0004\bk\u0010cR*\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bR\u0010Q\u0012\u0004\bo\u0010V\u001a\u0004\bm\u0010I\"\u0004\bn\u0010TR*\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\r\u0010Q\u0012\u0004\br\u0010V\u001a\u0004\bp\u0010I\"\u0004\bq\u0010TR*\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b[\u0010Q\u0012\u0004\bu\u0010V\u001a\u0004\bs\u0010I\"\u0004\bt\u0010TR(\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b`\u0010Q\u0012\u0004\bx\u0010V\u001a\u0004\bv\u0010I\"\u0004\bw\u0010TR*\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\by\u0010Q\u0012\u0004\b|\u0010V\u001a\u0004\bz\u0010I\"\u0004\b{\u0010TR*\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b}\u0010Q\u0012\u0004\b\u007f\u0010V\u001a\u0004\be\u0010I\"\u0004\b~\u0010TR-\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bC\u0010Q\u0012\u0005\b\u0082\u0001\u0010V\u001a\u0005\b\u0080\u0001\u0010I\"\u0005\b\u0081\u0001\u0010TR-\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bf\u0010Q\u0012\u0005\b\u0085\u0001\u0010V\u001a\u0005\b\u0083\u0001\u0010I\"\u0005\b\u0084\u0001\u0010TR4\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0086\u0001\u0010_\u0012\u0005\b\u0089\u0001\u0010V\u001a\u0005\b\u0087\u0001\u0010a\"\u0005\b\u0088\u0001\u0010cR4\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u008a\u0001\u0010_\u0012\u0005\b\u008d\u0001\u0010V\u001a\u0005\b\u008b\u0001\u0010a\"\u0005\b\u008c\u0001\u0010cR.\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u008e\u0001\u0010Q\u0012\u0005\b\u0091\u0001\u0010V\u001a\u0005\b\u008f\u0001\u0010I\"\u0005\b\u0090\u0001\u0010TR.\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0092\u0001\u0010Q\u0012\u0005\b\u0095\u0001\u0010V\u001a\u0005\b\u0093\u0001\u0010I\"\u0005\b\u0094\u0001\u0010TR.\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0080\u0001\u0010Q\u0012\u0005\b\u0098\u0001\u0010V\u001a\u0005\b\u0096\u0001\u0010I\"\u0005\b\u0097\u0001\u0010TR2\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bD\u0010_\u0012\u0005\b\u009a\u0001\u0010V\u001a\u0004\by\u0010a\"\u0005\b\u0099\u0001\u0010cR.\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u008f\u0001\u0010Q\u0012\u0005\b\u009d\u0001\u0010V\u001a\u0005\b\u009b\u0001\u0010I\"\u0005\b\u009c\u0001\u0010TR0\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b\u0093\u0001\u0010\u009e\u0001\u0012\u0005\b¢\u0001\u0010V\u001a\u0005\b^\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R-\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\b\f\u0010Q\u0012\u0005\b¥\u0001\u0010V\u001a\u0005\b£\u0001\u0010I\"\u0005\b¤\u0001\u0010TR/\u0010!\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bj\u0010¦\u0001\u0012\u0005\bª\u0001\u0010V\u001a\u0005\b}\u0010§\u0001\"\u0006\b¨\u0001\u0010©\u0001R.\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0083\u0001\u0010Q\u0012\u0005\b¬\u0001\u0010V\u001a\u0005\b\u0086\u0001\u0010I\"\u0005\b«\u0001\u0010TR2\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u001a\n\u0004\bW\u0010_\u0012\u0005\b®\u0001\u0010V\u001a\u0004\b\f\u0010a\"\u0005\b\u00ad\u0001\u0010cR.\u0010%\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0096\u0001\u0010Q\u0012\u0005\b°\u0001\u0010V\u001a\u0005\b\u008e\u0001\u0010I\"\u0005\b¯\u0001\u0010TR.\u0010&\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\b\u0087\u0001\u0010Q\u0012\u0005\b²\u0001\u0010V\u001a\u0005\b\u0092\u0001\u0010I\"\u0005\b±\u0001\u0010TR0\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b\u008b\u0001\u0010³\u0001\u0012\u0005\b·\u0001\u0010V\u001a\u0005\bi\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R/\u0010*\u001a\u0004\u0018\u00010)8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\bA\u0010¸\u0001\u0012\u0005\b¼\u0001\u0010V\u001a\u0005\b\r\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R-\u0010+\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001b\n\u0004\bF\u0010Q\u0012\u0005\b¿\u0001\u0010V\u001a\u0005\b½\u0001\u0010I\"\u0005\b¾\u0001\u0010TR.\u0010,\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u001c\n\u0005\bÀ\u0001\u0010Q\u0012\u0005\bÃ\u0001\u0010V\u001a\u0005\bÁ\u0001\u0010I\"\u0005\bÂ\u0001\u0010TR0\u0010.\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b?\u0010Ä\u0001\u0012\u0005\bÇ\u0001\u0010V\u001a\u0006\b\u008a\u0001\u0010Å\u0001\"\u0006\bÀ\u0001\u0010Æ\u0001R1\u00100\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\bÈ\u0001\u0010É\u0001\u0012\u0005\bÎ\u0001\u0010V\u001a\u0006\bÊ\u0001\u0010Ë\u0001\"\u0006\bÌ\u0001\u0010Í\u0001¨\u0006Ù\u0001"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;", "Lqn/a;", "", "defaultDescription", "title", "description", "", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription;", "descriptions", "imageUrl", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;", "thumbnails", "w", "h", "link", "parameter", "pTime", "badgeUrl", "placeLabel", "time", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;", "weatherMains", "weatherSubs", "rank", "star", "type", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult;", "gameResults", "id", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "additionalScore", "code", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;", "gameStatus", "leagueCode", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo;", "teamInfos", "nineteen", "percentage", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;", "cover", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;", "defaultResult", "webPUrl", "linkCustomAndroid", "Lkotlinx/serialization/json/JsonPrimitive;", "myId", "Lkotlinx/serialization/json/JsonElement;", "notRender", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;Ljava/lang/String;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonPrimitive;Lkotlinx/serialization/json/JsonElement;)V", "", "seen0", "seen1", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;Ljava/lang/String;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/json/JsonPrimitive;Lkotlinx/serialization/json/JsonElement;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "G", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "D", "()I", "m", "t", "", "E", "()Z", "a", "()Ljava/lang/String;", "b", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "setDefaultDescription", "(Ljava/lang/String;)V", "getDefaultDescription$annotations", "()V", "z", "setTitle", "getTitle$annotations", "c", "i", "setDescription", "getDescription$annotations", "d", "Ljava/util/List;", "j", "()Ljava/util/List;", "setDescriptions", "(Ljava/util/List;)V", "getDescriptions$annotations", "e", "n", "setImageUrl", "getImageUrl$annotations", "f", "x", "setThumbnails", "getThumbnails$annotations", "getW", "setW", "getW$annotations", "getH", "setH", "getH$annotations", "getLink", "setLink", "getLink$annotations", "getParameter", "setParameter", "getParameter$annotations", "k", "getPTime", "setPTime", "getPTime$annotations", "l", "setBadgeUrl", "getBadgeUrl$annotations", "s", "setPlaceLabel", "getPlaceLabel$annotations", "y", "setTime", "getTime$annotations", "o", "B", "setWeatherMains", "getWeatherMains$annotations", "p", "C", "setWeatherSubs", "getWeatherSubs$annotations", "q", "u", "setRank", "getRank$annotations", "r", "v", "setStar", "getStar$annotations", "A", "setType", "getType$annotations", "setGameResults", "getGameResults$annotations", "getId", "setId", "getId$annotations", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "()Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "setAdditionalScore", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;)V", "getAdditionalScore$annotations", "getCode", "setCode", "getCode$annotations", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;", "()Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;", "setGameStatus", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;)V", "getGameStatus$annotations", "setLeagueCode", "getLeagueCode$annotations", "setTeamInfos", "getTeamInfos$annotations", "setNineteen", "getNineteen$annotations", "setPercentage", "getPercentage$annotations", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;", "()Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;", "setCover", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;)V", "getCover$annotations", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;", "()Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;", "setDefaultResult", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;)V", "getDefaultResult$annotations", "getWebPUrl", "setWebPUrl", "getWebPUrl$annotations", "F", "getLinkCustomAndroid", "setLinkCustomAndroid", "getLinkCustomAndroid$annotations", "Lkotlinx/serialization/json/JsonPrimitive;", "()Lkotlinx/serialization/json/JsonPrimitive;", "(Lkotlinx/serialization/json/JsonPrimitive;)V", "getMyId$annotations", "H", "Lkotlinx/serialization/json/JsonElement;", "getNotRender", "()Lkotlinx/serialization/json/JsonElement;", "setNotRender", "(Lkotlinx/serialization/json/JsonElement;)V", "getNotRender$annotations", "Companion", "SearchResultDescription", "SearchResultImage", "SearchResultGameStatus", "SearchResultAdditionalScore", "SearchResultTeamInfo", "SearchResultWeatherInfo", "SearchResultGameResult", "SearchResultCover", "SearchResultDefaultResult", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SearchResultBody implements qn.a {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int I = 8;

    @JvmField
    public static final KSerializer<Object>[] J;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    public String nineteen;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    public String percentage;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    public SearchResultCover cover;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    public SearchResultDefaultResult defaultResult;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    public String webPUrl;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    public String linkCustomAndroid;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    public JsonPrimitive myId;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    public JsonElement notRender;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String defaultDescription;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String description;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public List<SearchResultDescription> descriptions;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String imageUrl;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public List<SearchResultImage> thumbnails;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String w;
    public String h;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String link;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String parameter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String pTime;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public String badgeUrl;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public String placeLabel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public String time;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public List<SearchResultWeatherInfo> weatherMains;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public List<SearchResultWeatherInfo> weatherSubs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public String rank;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public String star;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public String type;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    public List<SearchResultGameResult> gameResults;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    public String id;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    public SearchResultAdditionalScore additionalScore;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    public String code;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    public SearchResultGameStatus gameStatus;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    public String leagueCode;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata and from toString */
    public List<SearchResultTeamInfo> teamInfos;

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<SearchResultBody> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002\u0016'B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u0017\u0012\u0004\b \u0010\u001d\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR0\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b&\u0010\u001d\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "", "", "description", "type", "", "scoreList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "getDescription$annotations", "()V", "d", "setType", "getType$annotations", "c", "Ljava/util/List;", "()Ljava/util/List;", "setScoreList", "(Ljava/util/List;)V", "getScoreList$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultAdditionalScore {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int d = 8;

        @JvmField
        public static final KSerializer<Object>[] e = {null, null, new f<>(Y0.a)};

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String description;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public List<String> scoreList;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultAdditionalScore> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultAdditionalScore.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultAdditionalScore;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultAdditionalScore> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultAdditionalScore", aVar, 3);
                j0.p("DE", true);
                j0.p("TP", true);
                j0.p("NL", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultAdditionalScore deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                List list;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                My0.c[] cVarArr = SearchResultAdditionalScore.e;
                String str3 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    String str4 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    String str5 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    list = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], (Object) null);
                    str2 = str5;
                    i = 7;
                    str = str4;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    String str6 = null;
                    List list2 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i2 |= 1;
                        } else if (iU == 1) {
                            str6 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str6);
                            i2 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            list2 = (List) cVarB.y(serialDescriptor, 2, cVarArr[2], list2);
                            i2 |= 4;
                        }
                    }
                    i = i2;
                    str = str3;
                    str2 = str6;
                    list = list2;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultAdditionalScore(i, str, str2, list, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultAdditionalScore value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultAdditionalScore.e(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer[] kSerializerArr = SearchResultAdditionalScore.e;
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(kSerializerArr[2])};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public SearchResultAdditionalScore() {
            this((String) null, (String) null, (List) null, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void e(SearchResultAdditionalScore self, d output, SerialDescriptor serialDesc) {
            p[] pVarArr = e;
            if (output.o(serialDesc, 0) || self.description != null) {
                output.z(serialDesc, 0, Y0.a, self.description);
            }
            if (output.o(serialDesc, 1) || self.type != null) {
                output.z(serialDesc, 1, Y0.a, self.type);
            }
            if (!output.o(serialDesc, 2) && self.scoreList == null) {
                return;
            }
            output.z(serialDesc, 2, pVarArr[2], self.scoreList);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public final List<String> c() {
            return this.scoreList;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getType() {
            return this.type;
        }

        public /* synthetic */ SearchResultAdditionalScore(int i, String str, String str2, List list, T0 t0) {
            if ((i & 1) == 0) {
                this.description = null;
            } else {
                this.description = str;
            }
            if ((i & 2) == 0) {
                this.type = null;
            } else {
                this.type = str2;
            }
            if ((i & 4) == 0) {
                this.scoreList = null;
            } else {
                this.scoreList = list;
            }
        }

        public SearchResultAdditionalScore(String str, String str2, List<String> list) {
            this.description = str;
            this.type = str2;
            this.scoreList = list;
        }

        public /* synthetic */ SearchResultAdditionalScore(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0014\u001eB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0012\u0010\u0015\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;", "", "", "imageUrl", "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "b", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "getImageUrl$annotations", "()V", "getTitle", "setTitle", "getTitle$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultCover {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int c = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String imageUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String title;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultCover> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultCover.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultCover;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultCover> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultCover", aVar, 2);
                j0.p("I", true);
                j0.p("T", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultCover deserialize(Decoder decoder) throws UnknownFieldException {
                String str;
                int i;
                String str2;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    str2 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    str = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    str = null;
                    String str3 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            str = (String) cVarB.y(serialDescriptor, 1, Y0.a, str);
                            i2 |= 2;
                        }
                    }
                    i = i2;
                    str2 = str3;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultCover(i, str2, str, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultCover value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultCover.b(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SearchResultCover() {
            String str = null;
            this(str, str, 3, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void b(SearchResultCover self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.imageUrl != null) {
                output.z(serialDesc, 0, Y0.a, self.imageUrl);
            }
            if (!output.o(serialDesc, 1) && self.title == null) {
                return;
            }
            output.z(serialDesc, 1, Y0.a, self.title);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        public /* synthetic */ SearchResultCover(int i, String str, String str2, T0 t0) {
            if ((i & 1) == 0) {
                this.imageUrl = null;
            } else {
                this.imageUrl = str;
            }
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str2;
            }
        }

        public SearchResultCover(String str, String str2) {
            this.imageUrl = str;
            this.title = str2;
        }

        public /* synthetic */ SearchResultCover(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0014\u001eB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0015\u0012\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u0014\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;", "", "", "resultText", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setResultText", "(Ljava/lang/String;)V", "getResultText$annotations", "()V", "setDescription", "getDescription$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultDefaultResult {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int c = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String resultText;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String description;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultDefaultResult> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultDefaultResult.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDefaultResult;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultDefaultResult> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultDefaultResult", aVar, 2);
                j0.p("T", true);
                j0.p("DE", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultDefaultResult deserialize(Decoder decoder) throws UnknownFieldException {
                String str;
                int i;
                String str2;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    str2 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    str = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    str = null;
                    String str3 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            str = (String) cVarB.y(serialDescriptor, 1, Y0.a, str);
                            i2 |= 2;
                        }
                    }
                    i = i2;
                    str2 = str3;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultDefaultResult(i, str2, str, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultDefaultResult value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultDefaultResult.c(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SearchResultDefaultResult() {
            String str = null;
            this(str, str, 3, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void c(SearchResultDefaultResult self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.resultText != null) {
                output.z(serialDesc, 0, Y0.a, self.resultText);
            }
            if (!output.o(serialDesc, 1) && self.description == null) {
                return;
            }
            output.z(serialDesc, 1, Y0.a, self.description);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getResultText() {
            return this.resultText;
        }

        public /* synthetic */ SearchResultDefaultResult(int i, String str, String str2, T0 t0) {
            if ((i & 1) == 0) {
                this.resultText = null;
            } else {
                this.resultText = str;
            }
            if ((i & 2) == 0) {
                this.description = null;
            } else {
                this.description = str2;
            }
        }

        public SearchResultDefaultResult(String str, String str2) {
            this.resultText = str;
            this.description = str2;
        }

        public /* synthetic */ SearchResultDefaultResult(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0014\u001eB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0015\u0012\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u0014\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription;", "", "", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getTitle$annotations", "()V", "setDescription", "getDescription$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultDescription {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int c = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String description;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultDescription> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultDescription.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultDescription;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultDescription> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultDescription", aVar, 2);
                j0.p("T", true);
                j0.p("DE", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultDescription deserialize(Decoder decoder) throws UnknownFieldException {
                String str;
                int i;
                String str2;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    str2 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    str = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    str = null;
                    String str3 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            str = (String) cVarB.y(serialDescriptor, 1, Y0.a, str);
                            i2 |= 2;
                        }
                    }
                    i = i2;
                    str2 = str3;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultDescription(i, str2, str, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultDescription value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultDescription.c(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SearchResultDescription() {
            String str = null;
            this(str, str, 3, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void c(SearchResultDescription self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.title != null) {
                output.z(serialDesc, 0, Y0.a, self.title);
            }
            if (!output.o(serialDesc, 1) && self.description == null) {
                return;
            }
            output.z(serialDesc, 1, Y0.a, self.description);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ SearchResultDescription(int i, String str, String str2, T0 t0) {
            if ((i & 1) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 2) == 0) {
                this.description = null;
            } else {
                this.description = str2;
            }
        }

        public SearchResultDescription(String str, String str2) {
            this.title = str;
            this.description = str2;
        }

        public /* synthetic */ SearchResultDescription(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 &2\u00020\u0001:\u0002\u0016&B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u001e\u0012\u0004\b#\u0010\u001d\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010\u001e\u0012\u0004\b%\u0010\u001d\u001a\u0004\b\u0016\u0010 \"\u0004\b$\u0010\"¨\u0006'"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult;", "", "Lkotlinx/serialization/json/JsonPrimitive;", "id", "", "resultText", "description", "<init>", "(Lkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILkotlinx/serialization/json/JsonPrimitive;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Lkotlinx/serialization/json/JsonPrimitive;", "b", "()Lkotlinx/serialization/json/JsonPrimitive;", "setId", "(Lkotlinx/serialization/json/JsonPrimitive;)V", "getId$annotations", "()V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setResultText", "(Ljava/lang/String;)V", "getResultText$annotations", "setDescription", "getDescription$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultGameResult {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int d = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public JsonPrimitive id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String resultText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String description;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultGameResult> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultGameResult.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameResult;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultGameResult> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultGameResult", aVar, 3);
                j0.p("ID", true);
                j0.p("T", true);
                j0.p("DE", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultGameResult deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                JsonPrimitive jsonPrimitive;
                String str;
                String str2;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                JsonPrimitive jsonPrimitive2 = null;
                if (cVarB.i()) {
                    JsonPrimitive jsonPrimitive3 = (JsonPrimitive) cVarB.y(serialDescriptor, 0, F.a, (Object) null);
                    Y0 y0 = Y0.a;
                    String str3 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    jsonPrimitive = jsonPrimitive3;
                    str2 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                    str = str3;
                    i = 7;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    String str4 = null;
                    String str5 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            jsonPrimitive2 = (JsonPrimitive) cVarB.y(serialDescriptor, 0, F.a, jsonPrimitive2);
                            i2 |= 1;
                        } else if (iU == 1) {
                            str4 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str4);
                            i2 |= 2;
                        } else {
                            if (iU != 2) {
                                throw new UnknownFieldException(iU);
                            }
                            str5 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str5);
                            i2 |= 4;
                        }
                    }
                    i = i2;
                    jsonPrimitive = jsonPrimitive2;
                    str = str4;
                    str2 = str5;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultGameResult(i, jsonPrimitive, str, str2, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultGameResult value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultGameResult.d(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                KSerializer<?> kSerializerU = Ny0.a.u(F.a);
                Y0 y0 = Y0.a;
                return new KSerializer[]{kSerializerU, Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public SearchResultGameResult() {
            this((JsonPrimitive) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void d(SearchResultGameResult self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.id != null) {
                output.z(serialDesc, 0, F.a, self.id);
            }
            if (output.o(serialDesc, 1) || self.resultText != null) {
                output.z(serialDesc, 1, Y0.a, self.resultText);
            }
            if (!output.o(serialDesc, 2) && self.description == null) {
                return;
            }
            output.z(serialDesc, 2, Y0.a, self.description);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final JsonPrimitive getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getResultText() {
            return this.resultText;
        }

        public /* synthetic */ SearchResultGameResult(int i, JsonPrimitive jsonPrimitive, String str, String str2, T0 t0) {
            if ((i & 1) == 0) {
                this.id = null;
            } else {
                this.id = jsonPrimitive;
            }
            if ((i & 2) == 0) {
                this.resultText = null;
            } else {
                this.resultText = str;
            }
            if ((i & 4) == 0) {
                this.description = null;
            } else {
                this.description = str2;
            }
        }

        public SearchResultGameResult(JsonPrimitive jsonPrimitive, String str, String str2) {
            this.id = jsonPrimitive;
            this.resultText = str;
            this.description = str2;
        }

        public /* synthetic */ SearchResultGameResult(JsonPrimitive jsonPrimitive, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : jsonPrimitive, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0014\u001eB\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u0016\"\u0004\b\u0017\u0010\u0018R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u0015\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;", "", "", "code", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getCode$annotations", "()V", "b", "setDescription", "getDescription$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultGameStatus {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int c = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String code;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String description;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultGameStatus> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultGameStatus.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultGameStatus;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultGameStatus> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultGameStatus", aVar, 2);
                j0.p("CD", true);
                j0.p("DE", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultGameStatus deserialize(Decoder decoder) throws UnknownFieldException {
                String str;
                int i;
                String str2;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                T0 t0 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    str2 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    str = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    i = 3;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    str = null;
                    String str3 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str3 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str3);
                            i2 |= 1;
                        } else {
                            if (iU != 1) {
                                throw new UnknownFieldException(iU);
                            }
                            str = (String) cVarB.y(serialDescriptor, 1, Y0.a, str);
                            i2 |= 2;
                        }
                    }
                    i = i2;
                    str2 = str3;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultGameStatus(i, str2, str, t0);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultGameStatus value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultGameStatus.c(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public SearchResultGameStatus() {
            String str = null;
            this(str, str, 3, (DefaultConstructorMarker) str);
        }

        @JvmStatic
        public static final /* synthetic */ void c(SearchResultGameStatus self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.code != null) {
                output.z(serialDesc, 0, Y0.a, self.code);
            }
            if (!output.o(serialDesc, 1) && self.description == null) {
                return;
            }
            output.z(serialDesc, 1, Y0.a, self.description);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        public /* synthetic */ SearchResultGameStatus(int i, String str, String str2, T0 t0) {
            if ((i & 1) == 0) {
                this.code = null;
            } else {
                this.code = str;
            }
            if ((i & 2) == 0) {
                this.description = null;
            } else {
                this.description = str2;
            }
        }

        public SearchResultGameStatus(String str, String str2) {
            this.code = str;
            this.description = str2;
        }

        public /* synthetic */ SearchResultGameStatus(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 .2\u00020\u0001:\u0002\u0019.BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\n¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u0018J\r\u0010\u001a\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0018R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u001b\u0012\u0004\b \u0010!\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001c\u0010\u001b\u0012\u0004\b$\u0010!\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\"\u0010\u001b\u0012\u0004\b'\u0010!\u001a\u0004\b%\u0010\u001d\"\u0004\b&\u0010\u001fR*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b*\u0010!\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u001b\u0012\u0004\b-\u0010!\u001a\u0004\b+\u0010\u001d\"\u0004\b,\u0010\u001f¨\u0006/"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;", "", "", "imageUrl", "link", "w", "h", "time", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "e", "()I", "a", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "getImageUrl$annotations", "()V", "c", "setLink", "getLink$annotations", "getW", "setW", "getW$annotations", "getH", "setH", "getH$annotations", "getTime", "setTime", "getTime$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultImage {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int f = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String imageUrl;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String link;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String w;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String h;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public String time;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultImage> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultImage.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultImage;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultImage> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultImage", aVar, 5);
                j0.p("I", true);
                j0.p("L", true);
                j0.p("W", true);
                j0.p("H", true);
                j0.p("PT", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultImage deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                String str6 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    String str7 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    String str8 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    String str9 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                    String str10 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                    str5 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                    str4 = str10;
                    i = 31;
                    str3 = str9;
                    str2 = str8;
                    str = str7;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    String str11 = null;
                    String str12 = null;
                    String str13 = null;
                    String str14 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str6 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str6);
                            i2 |= 1;
                        } else if (iU == 1) {
                            str11 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str11);
                            i2 |= 2;
                        } else if (iU == 2) {
                            str12 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str12);
                            i2 |= 4;
                        } else if (iU == 3) {
                            str13 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str13);
                            i2 |= 8;
                        } else {
                            if (iU != 4) {
                                throw new UnknownFieldException(iU);
                            }
                            str14 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str14);
                            i2 |= 16;
                        }
                    }
                    i = i2;
                    str = str6;
                    str2 = str11;
                    str3 = str12;
                    str4 = str13;
                    str5 = str14;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultImage(i, str, str2, str3, str4, str5, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultImage value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultImage.f(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public SearchResultImage() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void f(SearchResultImage self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.imageUrl != null) {
                output.z(serialDesc, 0, Y0.a, self.imageUrl);
            }
            if (output.o(serialDesc, 1) || self.link != null) {
                output.z(serialDesc, 1, Y0.a, self.link);
            }
            if (output.o(serialDesc, 2) || self.w != null) {
                output.z(serialDesc, 2, Y0.a, self.w);
            }
            if (output.o(serialDesc, 3) || self.h != null) {
                output.z(serialDesc, 3, Y0.a, self.h);
            }
            if (!output.o(serialDesc, 4) && self.time == null) {
                return;
            }
            output.z(serialDesc, 4, Y0.a, self.time);
        }

        public final int a() {
            return j.c(this.h, 0);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        public final int d() {
            return j.c(this.time, 0);
        }

        public final int e() {
            return j.c(this.w, 0);
        }

        public /* synthetic */ SearchResultImage(int i, String str, String str2, String str3, String str4, String str5, T0 t0) {
            if ((i & 1) == 0) {
                this.imageUrl = null;
            } else {
                this.imageUrl = str;
            }
            if ((i & 2) == 0) {
                this.link = null;
            } else {
                this.link = str2;
            }
            if ((i & 4) == 0) {
                this.w = null;
            } else {
                this.w = str3;
            }
            if ((i & 8) == 0) {
                this.h = null;
            } else {
                this.h = str4;
            }
            if ((i & 16) == 0) {
                this.time = null;
            } else {
                this.time = str5;
            }
        }

        public SearchResultImage(String str, String str2, String str3, String str4, String str5) {
            this.imageUrl = str;
            this.link = str2;
            this.w = str3;
            this.h = str4;
            this.time = str5;
        }

        public /* synthetic */ SearchResultImage(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b%\b\u0007\u0018\u0000 <2\u00020\u0001:\u0002\u001b<Bs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rBu\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u001cR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010\u001e\u0012\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010!R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b&\u0010#\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010!R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010\u001e\u0012\u0004\b*\u0010#\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010!R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b+\u0010\u001e\u0012\u0004\b.\u0010#\u001a\u0004\b,\u0010\u001c\"\u0004\b-\u0010!R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010\u001e\u0012\u0004\b1\u0010#\u001a\u0004\b/\u0010\u001c\"\u0004\b0\u0010!R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010\u001e\u0012\u0004\b3\u0010#\u001a\u0004\b'\u0010\u001c\"\u0004\b2\u0010!R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b4\u0010\u001e\u0012\u0004\b6\u0010#\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010!R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u0010\u001e\u0012\u0004\b9\u0010#\u001a\u0004\b+\u0010\u001c\"\u0004\b8\u0010!R*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010\u001e\u0012\u0004\b;\u0010#\u001a\u0004\b7\u0010\u001c\"\u0004\b:\u0010!¨\u0006="}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo;", "Lqn/a;", "", "title", "imageUrl", "description", "score", "link", "badge", "percentage", "colorOfParty", "rank", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "j", "setTitle", "(Ljava/lang/String;)V", "getTitle$annotations", "()V", "f", "setImageUrl", "getImageUrl$annotations", "c", "e", "setDescription", "getDescription$annotations", "d", "i", "setScore", "getScore$annotations", "getLink", "setLink", "getLink$annotations", "setBadge", "getBadge$annotations", "g", "setPercentage", "getPercentage$annotations", "h", "setColorOfParty", "getColorOfParty$annotations", "setRank", "getRank$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultTeamInfo implements qn.a {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int j = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String title;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String imageUrl;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String description;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String score;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public String link;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public String badge;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public String percentage;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public String colorOfParty;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public String rank;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultTeamInfo> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultTeamInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultTeamInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultTeamInfo> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultTeamInfo", aVar, 9);
                j0.p("T", true);
                j0.p("I", true);
                j0.p("DE", true);
                j0.p("SC", true);
                j0.p("L", true);
                j0.p("BDG", true);
                j0.p("PE", true);
                j0.p("CP", true);
                j0.p("RA", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultTeamInfo deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                String str9;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                int i2 = 7;
                String str10 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    String str11 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    String str12 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    String str13 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                    String str14 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                    String str15 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                    String str16 = (String) cVarB.y(serialDescriptor, 5, y0, (Object) null);
                    String str17 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                    String str18 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                    str2 = (String) cVarB.y(serialDescriptor, 8, y0, (Object) null);
                    str = str18;
                    str3 = str17;
                    str4 = str16;
                    str9 = str14;
                    i = 511;
                    str5 = str15;
                    str8 = str13;
                    str7 = str12;
                    str6 = str11;
                } else {
                    boolean z = true;
                    int i3 = 0;
                    String str19 = null;
                    String str20 = null;
                    String str21 = null;
                    String str22 = null;
                    String str23 = null;
                    String str24 = null;
                    String str25 = null;
                    String str26 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        switch (iU) {
                            case -1:
                                z = false;
                                i2 = 7;
                                break;
                            case 0:
                                str10 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str10);
                                i3 |= 1;
                                i2 = 7;
                                break;
                            case 1:
                                str24 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str24);
                                i3 |= 2;
                                i2 = 7;
                                break;
                            case 2:
                                str25 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str25);
                                i3 |= 4;
                                i2 = 7;
                                break;
                            case 3:
                                str26 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str26);
                                i3 |= 8;
                                i2 = 7;
                                break;
                            case 4:
                                str23 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str23);
                                i3 |= 16;
                                i2 = 7;
                                break;
                            case 5:
                                str22 = (String) cVarB.y(serialDescriptor, 5, Y0.a, str22);
                                i3 |= 32;
                                i2 = 7;
                                break;
                            case 6:
                                str21 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str21);
                                i3 |= 64;
                                break;
                            case 7:
                                str19 = (String) cVarB.y(serialDescriptor, i2, Y0.a, str19);
                                i3 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                                break;
                            case 8:
                                str20 = (String) cVarB.y(serialDescriptor, 8, Y0.a, str20);
                                i3 |= 256;
                                break;
                            default:
                                throw new UnknownFieldException(iU);
                        }
                    }
                    i = i3;
                    str = str19;
                    str2 = str20;
                    str3 = str21;
                    str4 = str22;
                    str5 = str23;
                    str6 = str10;
                    str7 = str24;
                    str8 = str25;
                    str9 = str26;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultTeamInfo(i, str6, str7, str8, str9, str5, str4, str3, str, str2, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultTeamInfo value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultTeamInfo.k(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public SearchResultTeamInfo() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 511, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void k(SearchResultTeamInfo self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.title != null) {
                output.z(serialDesc, 0, Y0.a, self.title);
            }
            if (output.o(serialDesc, 1) || self.imageUrl != null) {
                output.z(serialDesc, 1, Y0.a, self.imageUrl);
            }
            if (output.o(serialDesc, 2) || self.description != null) {
                output.z(serialDesc, 2, Y0.a, self.description);
            }
            if (output.o(serialDesc, 3) || self.score != null) {
                output.z(serialDesc, 3, Y0.a, self.score);
            }
            if (output.o(serialDesc, 4) || self.link != null) {
                output.z(serialDesc, 4, Y0.a, self.link);
            }
            if (output.o(serialDesc, 5) || self.badge != null) {
                output.z(serialDesc, 5, Y0.a, self.badge);
            }
            if (output.o(serialDesc, 6) || self.percentage != null) {
                output.z(serialDesc, 6, Y0.a, self.percentage);
            }
            if (output.o(serialDesc, 7) || self.colorOfParty != null) {
                output.z(serialDesc, 7, Y0.a, self.colorOfParty);
            }
            if (!output.o(serialDesc, 8) && self.rank == null) {
                return;
            }
            output.z(serialDesc, 8, Y0.a, self.rank);
        }

        @Override // qn.a
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getLink() {
            return this.link;
        }

        @Override // qn.a
        /* JADX INFO: renamed from: b */
        public String getLinkCustomAndroid() {
            return null;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getBadge() {
            return this.badge;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getColorOfParty() {
            return this.colorOfParty;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getImageUrl() {
            return this.imageUrl;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getPercentage() {
            return this.percentage;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getRank() {
            return this.rank;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getScore() {
            return this.score;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ SearchResultTeamInfo(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, T0 t0) {
            if ((i & 1) == 0) {
                this.title = null;
            } else {
                this.title = str;
            }
            if ((i & 2) == 0) {
                this.imageUrl = null;
            } else {
                this.imageUrl = str2;
            }
            if ((i & 4) == 0) {
                this.description = null;
            } else {
                this.description = str3;
            }
            if ((i & 8) == 0) {
                this.score = null;
            } else {
                this.score = str4;
            }
            if ((i & 16) == 0) {
                this.link = null;
            } else {
                this.link = str5;
            }
            if ((i & 32) == 0) {
                this.badge = null;
            } else {
                this.badge = str6;
            }
            if ((i & 64) == 0) {
                this.percentage = null;
            } else {
                this.percentage = str7;
            }
            if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
                this.colorOfParty = null;
            } else {
                this.colorOfParty = str8;
            }
            if ((i & 256) == 0) {
                this.rank = null;
            } else {
                this.rank = str9;
            }
        }

        public SearchResultTeamInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
            this.title = str;
            this.imageUrl = str2;
            this.description = str3;
            this.score = str4;
            this.link = str5;
            this.badge = str6;
            this.percentage = str7;
            this.colorOfParty = str8;
            this.rank = str9;
        }

        public /* synthetic */ SearchResultTeamInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str8, (i & 256) != 0 ? null : str9);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002\u0017*BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010\u0018\u0012\u0004\b\"\u0010\u001e\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001cR*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0019\u0010\u0018\u0012\u0004\b%\u0010\u001e\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b#\u0010\u0018\u0012\u0004\b'\u0010\u001e\u001a\u0004\b\u0017\u0010\u001a\"\u0004\b&\u0010\u001cR*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b \u0010\u0018\u0012\u0004\b)\u0010\u001e\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b(\u0010\u001c¨\u0006+"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;", "", "", "icon", "title", "temperature", "ampm", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", "getIcon$annotations", "()V", "b", "e", "setTitle", "getTitle$annotations", "d", "setTemperature", "getTemperature$annotations", "setAmpm", "getAmpm$annotations", "setDescription", "getDescription$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @o
    public static final class SearchResultWeatherInfo {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int f = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public String icon;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public String temperature;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public String ampm;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public String description;

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public Companion() {
            }

            public final KSerializer<SearchResultWeatherInfo> serializer() {
                return a.a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX INFO: compiled from: SearchResultBody.kt */
        @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.SearchResultWeatherInfo.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody$SearchResultWeatherInfo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @Deprecated
        public /* synthetic */ class a implements N<SearchResultWeatherInfo> {
            public static final a a;
            public static final int b;
            private static final SerialDescriptor descriptor;

            static {
                a aVar = new a();
                a = aVar;
                b = 8;
                J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody.SearchResultWeatherInfo", aVar, 5);
                j0.p("IC", true);
                j0.p("T", true);
                j0.p("TE", true);
                j0.p("AP", true);
                j0.p("DE", true);
                descriptor = j0;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SearchResultWeatherInfo deserialize(Decoder decoder) throws UnknownFieldException {
                int i;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                Intrinsics.j(decoder, "decoder");
                SerialDescriptor serialDescriptor = descriptor;
                c cVarB = decoder.b(serialDescriptor);
                String str6 = null;
                if (cVarB.i()) {
                    Y0 y0 = Y0.a;
                    String str7 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                    String str8 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                    String str9 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                    String str10 = (String) cVarB.y(serialDescriptor, 3, y0, (Object) null);
                    str5 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                    str4 = str10;
                    i = 31;
                    str3 = str9;
                    str2 = str8;
                    str = str7;
                } else {
                    boolean z = true;
                    int i2 = 0;
                    String str11 = null;
                    String str12 = null;
                    String str13 = null;
                    String str14 = null;
                    while (z) {
                        int iU = cVarB.u(serialDescriptor);
                        if (iU == -1) {
                            z = false;
                        } else if (iU == 0) {
                            str6 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str6);
                            i2 |= 1;
                        } else if (iU == 1) {
                            str11 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str11);
                            i2 |= 2;
                        } else if (iU == 2) {
                            str12 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str12);
                            i2 |= 4;
                        } else if (iU == 3) {
                            str13 = (String) cVarB.y(serialDescriptor, 3, Y0.a, str13);
                            i2 |= 8;
                        } else {
                            if (iU != 4) {
                                throw new UnknownFieldException(iU);
                            }
                            str14 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str14);
                            i2 |= 16;
                        }
                    }
                    i = i2;
                    str = str6;
                    str2 = str11;
                    str3 = str12;
                    str4 = str13;
                    str5 = str14;
                }
                cVarB.c(serialDescriptor);
                return new SearchResultWeatherInfo(i, str, str2, str3, str4, str5, (T0) null);
            }

            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public final void serialize(Encoder encoder, SearchResultWeatherInfo value) {
                Intrinsics.j(encoder, "encoder");
                Intrinsics.j(value, "value");
                SerialDescriptor serialDescriptor = descriptor;
                d dVarB = encoder.b(serialDescriptor);
                SearchResultWeatherInfo.f(value, dVarB, serialDescriptor);
                dVarB.c(serialDescriptor);
            }

            public final KSerializer<?>[] childSerializers() {
                Y0 y0 = Y0.a;
                return new KSerializer[]{Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(y0)};
            }

            public final SerialDescriptor getDescriptor() {
                return descriptor;
            }
        }

        public SearchResultWeatherInfo() {
            this((String) null, (String) null, (String) null, (String) null, (String) null, 31, (DefaultConstructorMarker) null);
        }

        @JvmStatic
        public static final /* synthetic */ void f(SearchResultWeatherInfo self, d output, SerialDescriptor serialDesc) {
            if (output.o(serialDesc, 0) || self.icon != null) {
                output.z(serialDesc, 0, Y0.a, self.icon);
            }
            if (output.o(serialDesc, 1) || self.title != null) {
                output.z(serialDesc, 1, Y0.a, self.title);
            }
            if (output.o(serialDesc, 2) || self.temperature != null) {
                output.z(serialDesc, 2, Y0.a, self.temperature);
            }
            if (output.o(serialDesc, 3) || self.ampm != null) {
                output.z(serialDesc, 3, Y0.a, self.ampm);
            }
            if (!output.o(serialDesc, 4) && self.description == null) {
                return;
            }
            output.z(serialDesc, 4, Y0.a, self.description);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAmpm() {
            return this.ampm;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTemperature() {
            return this.temperature;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ SearchResultWeatherInfo(int i, String str, String str2, String str3, String str4, String str5, T0 t0) {
            if ((i & 1) == 0) {
                this.icon = null;
            } else {
                this.icon = str;
            }
            if ((i & 2) == 0) {
                this.title = null;
            } else {
                this.title = str2;
            }
            if ((i & 4) == 0) {
                this.temperature = null;
            } else {
                this.temperature = str3;
            }
            if ((i & 8) == 0) {
                this.ampm = null;
            } else {
                this.ampm = str4;
            }
            if ((i & 16) == 0) {
                this.description = null;
            } else {
                this.description = str5;
            }
        }

        public SearchResultWeatherInfo(String str, String str2, String str3, String str4, String str5) {
            this.icon = str;
            this.title = str2;
            this.temperature = str3;
            this.ampm = str4;
            this.description = str5;
        }

        public /* synthetic */ SearchResultWeatherInfo(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
        }
    }

    /* JADX INFO: compiled from: SearchResultBody.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/bubble/sharp/model/SearchResultBody.$serializer", "LQy0/N;", "Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/bubble/sharp/model/SearchResultBody;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<SearchResultBody> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.bubble.sharp.model.SearchResultBody", aVar, 34);
            j0.p("D", true);
            j0.p("T", true);
            j0.p("DE", true);
            j0.p("DL", true);
            j0.p("I", true);
            j0.p("IL", true);
            j0.p("W", true);
            j0.p("H", true);
            j0.p("L", true);
            j0.p("P", true);
            j0.p("PT", true);
            j0.p("BDG", true);
            j0.p("PL", true);
            j0.p("TM", true);
            j0.p("MA", true);
            j0.p("SU", true);
            j0.p("RA", true);
            j0.p("ST", true);
            j0.p("TP", true);
            j0.p("RT", true);
            j0.p("ID", true);
            j0.p("AS", true);
            j0.p("CD", true);
            j0.p("GS", true);
            j0.p("LC", true);
            j0.p("VS", true);
            j0.p("NT", true);
            j0.p("PE", true);
            j0.p("CV", true);
            j0.p("DR", true);
            j0.p("WPI", true);
            j0.p("LCA", true);
            j0.p("MI", true);
            j0.p("NR", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SearchResultBody deserialize(Decoder decoder) throws UnknownFieldException {
            String str;
            String str2;
            String str3;
            String str4;
            List list;
            SearchResultGameStatus searchResultGameStatus;
            String str5;
            JsonElement jsonElement;
            String str6;
            String str7;
            String str8;
            JsonPrimitive jsonPrimitive;
            SearchResultCover searchResultCover;
            String str9;
            String str10;
            SearchResultAdditionalScore searchResultAdditionalScore;
            List list2;
            String str11;
            String str12;
            List list3;
            SearchResultDefaultResult searchResultDefaultResult;
            String str13;
            String str14;
            String str15;
            String str16;
            List list4;
            String str17;
            int i;
            String str18;
            String str19;
            String str20;
            List list5;
            String str21;
            List list6;
            String str22;
            int i2;
            SearchResultAdditionalScore searchResultAdditionalScore2;
            String str23;
            String str24;
            SearchResultDefaultResult searchResultDefaultResult2;
            String str25;
            String str26;
            List list7;
            String str27;
            String str28;
            String str29;
            String str30;
            String str31;
            String str32;
            String str33;
            int i3;
            List list8;
            String str34;
            String str35;
            String str36;
            List list9;
            String str37;
            int i4;
            List list10;
            String str38;
            String str39;
            List list11;
            String str40;
            String str41;
            String str42;
            List list12;
            SearchResultAdditionalScore searchResultAdditionalScore3;
            String str43;
            String str44;
            String str45;
            String str46;
            String str47;
            String str48;
            List list13;
            String str49;
            String str50;
            List list14;
            String str51;
            String str52;
            SearchResultAdditionalScore searchResultAdditionalScore4;
            String str53;
            String str54;
            String str55;
            List list15;
            int i5;
            SearchResultAdditionalScore searchResultAdditionalScore5;
            SearchResultAdditionalScore searchResultAdditionalScore6;
            int i6;
            SearchResultAdditionalScore searchResultAdditionalScore7;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = SearchResultBody.J;
            String str56 = null;
            if (cVarB.i()) {
                Y0 y0 = Y0.a;
                String str57 = (String) cVarB.y(serialDescriptor, 0, y0, (Object) null);
                String str58 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String strH = cVarB.h(serialDescriptor, 2);
                List list16 = (List) cVarB.y(serialDescriptor, 3, cVarArr[3], (Object) null);
                String str59 = (String) cVarB.y(serialDescriptor, 4, y0, (Object) null);
                List list17 = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], (Object) null);
                String str60 = (String) cVarB.y(serialDescriptor, 6, y0, (Object) null);
                String str61 = (String) cVarB.y(serialDescriptor, 7, y0, (Object) null);
                String str62 = (String) cVarB.y(serialDescriptor, 8, y0, (Object) null);
                String strH2 = cVarB.h(serialDescriptor, 9);
                String str63 = (String) cVarB.y(serialDescriptor, 10, y0, (Object) null);
                String str64 = (String) cVarB.y(serialDescriptor, 11, y0, (Object) null);
                String str65 = (String) cVarB.y(serialDescriptor, 12, y0, (Object) null);
                String str66 = (String) cVarB.y(serialDescriptor, 13, y0, (Object) null);
                List list18 = (List) cVarB.y(serialDescriptor, 14, cVarArr[14], (Object) null);
                List list19 = (List) cVarB.y(serialDescriptor, 15, cVarArr[15], (Object) null);
                String str67 = (String) cVarB.y(serialDescriptor, 16, y0, (Object) null);
                String str68 = (String) cVarB.y(serialDescriptor, 17, y0, (Object) null);
                String str69 = (String) cVarB.y(serialDescriptor, 18, y0, (Object) null);
                List list20 = (List) cVarB.y(serialDescriptor, 19, cVarArr[19], (Object) null);
                str = (String) cVarB.y(serialDescriptor, 20, y0, (Object) null);
                SearchResultAdditionalScore searchResultAdditionalScore8 = (SearchResultAdditionalScore) cVarB.y(serialDescriptor, 21, SearchResultAdditionalScore.a.a, (Object) null);
                String str70 = (String) cVarB.y(serialDescriptor, 22, y0, (Object) null);
                SearchResultGameStatus searchResultGameStatus2 = (SearchResultGameStatus) cVarB.y(serialDescriptor, 23, SearchResultGameStatus.a.a, (Object) null);
                String str71 = (String) cVarB.y(serialDescriptor, 24, y0, (Object) null);
                List list21 = (List) cVarB.y(serialDescriptor, 25, cVarArr[25], (Object) null);
                String str72 = (String) cVarB.y(serialDescriptor, 26, y0, (Object) null);
                String str73 = (String) cVarB.y(serialDescriptor, 27, y0, (Object) null);
                SearchResultCover searchResultCover2 = (SearchResultCover) cVarB.y(serialDescriptor, 28, SearchResultCover.a.a, (Object) null);
                SearchResultDefaultResult searchResultDefaultResult3 = (SearchResultDefaultResult) cVarB.y(serialDescriptor, 29, SearchResultDefaultResult.a.a, (Object) null);
                String str74 = (String) cVarB.y(serialDescriptor, 30, y0, (Object) null);
                String str75 = (String) cVarB.y(serialDescriptor, 31, y0, (Object) null);
                jsonPrimitive = (JsonPrimitive) cVarB.y(serialDescriptor, 32, F.a, (Object) null);
                jsonElement = (JsonElement) cVarB.y(serialDescriptor, 33, r.a, (Object) null);
                str4 = str74;
                i = -1;
                list4 = list16;
                str18 = strH2;
                str3 = str61;
                str17 = str60;
                str20 = strH;
                str19 = str62;
                str16 = str59;
                str21 = str63;
                str14 = str58;
                str8 = str72;
                str15 = str64;
                str10 = str75;
                searchResultDefaultResult = searchResultDefaultResult3;
                searchResultCover = searchResultCover2;
                str11 = str73;
                list = list21;
                searchResultGameStatus = searchResultGameStatus2;
                str6 = str71;
                searchResultAdditionalScore = searchResultAdditionalScore8;
                str5 = str70;
                list2 = list20;
                str12 = str67;
                str22 = str68;
                list3 = list19;
                str7 = str69;
                list6 = list18;
                str2 = str57;
                str9 = str65;
                list5 = list17;
                str13 = str66;
                i2 = 3;
            } else {
                int i7 = 3;
                int i8 = 5;
                int i9 = 0;
                int i10 = 0;
                SearchResultAdditionalScore searchResultAdditionalScore9 = null;
                String str76 = null;
                SearchResultDefaultResult searchResultDefaultResult4 = null;
                String str77 = null;
                List list22 = null;
                SearchResultGameStatus searchResultGameStatus3 = null;
                String str78 = null;
                String str79 = null;
                String str80 = null;
                String str81 = null;
                String strH3 = null;
                String str82 = null;
                String str83 = null;
                String str84 = null;
                List list23 = null;
                String str85 = null;
                List list24 = null;
                String str86 = null;
                String str87 = null;
                String str88 = null;
                String str89 = null;
                String str90 = null;
                String str91 = null;
                String str92 = null;
                List list25 = null;
                List list26 = null;
                String str93 = null;
                String str94 = null;
                String str95 = null;
                List list27 = null;
                int i11 = 2;
                int i12 = 1;
                boolean z = true;
                JsonElement jsonElement2 = null;
                JsonPrimitive jsonPrimitive2 = null;
                SearchResultCover searchResultCover3 = null;
                while (z) {
                    String str96 = str80;
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            searchResultAdditionalScore2 = searchResultAdditionalScore9;
                            str23 = str76;
                            str24 = str56;
                            searchResultDefaultResult2 = searchResultDefaultResult4;
                            str25 = str84;
                            str26 = str85;
                            list7 = list24;
                            str27 = str86;
                            str28 = str87;
                            str29 = str88;
                            str30 = str89;
                            str31 = str90;
                            str32 = str91;
                            str33 = str92;
                            i3 = i9;
                            list8 = list26;
                            str34 = str93;
                            str35 = str94;
                            str36 = str95;
                            list9 = list27;
                            str37 = str96;
                            i4 = i12;
                            list10 = list23;
                            Unit unit = Unit.a;
                            z = false;
                            str76 = str23;
                            searchResultAdditionalScore9 = searchResultAdditionalScore2;
                            str38 = str30;
                            str39 = str28;
                            searchResultDefaultResult4 = searchResultDefaultResult2;
                            str88 = str29;
                            list11 = list9;
                            str40 = str35;
                            str93 = str34;
                            str41 = str36;
                            str80 = str37;
                            str42 = str32;
                            list12 = list7;
                            str85 = str26;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 0:
                            searchResultAdditionalScore2 = searchResultAdditionalScore9;
                            str23 = str76;
                            str24 = str56;
                            searchResultDefaultResult2 = searchResultDefaultResult4;
                            int i13 = i12;
                            list10 = list23;
                            str26 = str85;
                            list7 = list24;
                            str27 = str86;
                            str28 = str87;
                            str29 = str88;
                            str30 = str89;
                            str31 = str90;
                            str32 = str91;
                            str33 = str92;
                            list8 = list26;
                            str34 = str93;
                            str35 = str94;
                            str36 = str95;
                            list9 = list27;
                            str37 = str96;
                            str25 = str84;
                            i4 = i13;
                            String str97 = (String) cVarB.y(serialDescriptor, 0, Y0.a, str83);
                            Unit unit2 = Unit.a;
                            str83 = str97;
                            i3 = i9 | 1;
                            str76 = str23;
                            searchResultAdditionalScore9 = searchResultAdditionalScore2;
                            str38 = str30;
                            str39 = str28;
                            searchResultDefaultResult4 = searchResultDefaultResult2;
                            str88 = str29;
                            list11 = list9;
                            str40 = str35;
                            str93 = str34;
                            str41 = str36;
                            str80 = str37;
                            str42 = str32;
                            list12 = list7;
                            str85 = str26;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 1:
                            SearchResultAdditionalScore searchResultAdditionalScore10 = searchResultAdditionalScore9;
                            str24 = str56;
                            searchResultDefaultResult2 = searchResultDefaultResult4;
                            str26 = str85;
                            list7 = list24;
                            str27 = str86;
                            str28 = str87;
                            str29 = str88;
                            str31 = str90;
                            str32 = str91;
                            str33 = str92;
                            list8 = list26;
                            str34 = str93;
                            str35 = str94;
                            str36 = str95;
                            list9 = list27;
                            str37 = str96;
                            int i14 = i12;
                            list10 = list23;
                            String str98 = (String) cVarB.y(serialDescriptor, i14, Y0.a, str84);
                            Unit unit3 = Unit.a;
                            str25 = str98;
                            i3 = i9 | 2;
                            i4 = i14;
                            str76 = str76;
                            searchResultAdditionalScore9 = searchResultAdditionalScore10;
                            str38 = str89;
                            str39 = str28;
                            searchResultDefaultResult4 = searchResultDefaultResult2;
                            str88 = str29;
                            list11 = list9;
                            str40 = str35;
                            str93 = str34;
                            str41 = str36;
                            str80 = str37;
                            str42 = str32;
                            list12 = list7;
                            str85 = str26;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 2:
                            String str99 = str76;
                            str24 = str56;
                            int i15 = i11;
                            str26 = str85;
                            list7 = list24;
                            str27 = str86;
                            str31 = str90;
                            str32 = str91;
                            str33 = str92;
                            list8 = list26;
                            str34 = str93;
                            str35 = str94;
                            str36 = str95;
                            str37 = str96;
                            String strH4 = cVarB.h(serialDescriptor, i15);
                            i3 = i9 | 4;
                            Unit unit4 = Unit.a;
                            str82 = strH4;
                            str25 = str84;
                            i11 = i15;
                            str76 = str99;
                            i4 = i12;
                            list10 = list23;
                            str39 = str87;
                            searchResultAdditionalScore9 = searchResultAdditionalScore9;
                            searchResultDefaultResult4 = searchResultDefaultResult4;
                            str38 = str89;
                            list11 = list27;
                            str88 = str88;
                            str40 = str35;
                            str93 = str34;
                            str41 = str36;
                            str80 = str37;
                            str42 = str32;
                            list12 = list7;
                            str85 = str26;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 3:
                            SearchResultAdditionalScore searchResultAdditionalScore11 = searchResultAdditionalScore9;
                            String str100 = str76;
                            str24 = str56;
                            String str101 = str85;
                            list7 = list24;
                            str27 = str86;
                            str31 = str90;
                            str32 = str91;
                            str33 = str92;
                            list8 = list26;
                            str36 = str95;
                            str37 = str96;
                            My0.c cVar = cVarArr[i7];
                            int i16 = i7;
                            str26 = str101;
                            List list28 = (List) cVarB.y(serialDescriptor, i16, cVar, list23);
                            Unit unit5 = Unit.a;
                            i3 = i9 | 8;
                            str76 = str100;
                            str25 = str84;
                            str39 = str87;
                            searchResultDefaultResult4 = searchResultDefaultResult4;
                            i4 = i12;
                            list10 = list28;
                            searchResultAdditionalScore9 = searchResultAdditionalScore11;
                            list11 = list27;
                            str38 = str89;
                            str40 = str94;
                            str93 = str93;
                            str88 = str88;
                            str41 = str36;
                            str80 = str37;
                            str42 = str32;
                            list12 = list7;
                            str85 = str26;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 4:
                            searchResultAdditionalScore3 = searchResultAdditionalScore9;
                            String str102 = str76;
                            str24 = str56;
                            str27 = str86;
                            str43 = str88;
                            str44 = str89;
                            str31 = str90;
                            str33 = str92;
                            list8 = list26;
                            String str103 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str85);
                            Unit unit6 = Unit.a;
                            i3 = i9 | 16;
                            str76 = str102;
                            str25 = str84;
                            str39 = str87;
                            searchResultDefaultResult4 = searchResultDefaultResult4;
                            i4 = i12;
                            list10 = list23;
                            list11 = list27;
                            str40 = str94;
                            str93 = str93;
                            str41 = str95;
                            str80 = str96;
                            str42 = str91;
                            list12 = list24;
                            str85 = str103;
                            searchResultAdditionalScore9 = searchResultAdditionalScore3;
                            str38 = str44;
                            str88 = str43;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 5:
                            searchResultAdditionalScore3 = searchResultAdditionalScore9;
                            String str104 = str76;
                            str24 = str56;
                            str43 = str88;
                            str44 = str89;
                            str31 = str90;
                            str33 = str92;
                            list8 = list26;
                            My0.c cVar2 = cVarArr[i8];
                            int i17 = i8;
                            str27 = str86;
                            List list29 = (List) cVarB.y(serialDescriptor, i17, cVar2, list24);
                            i3 = i9 | 32;
                            Unit unit7 = Unit.a;
                            str76 = str104;
                            str25 = str84;
                            str39 = str87;
                            searchResultDefaultResult4 = searchResultDefaultResult4;
                            i4 = i12;
                            list10 = list23;
                            list11 = list27;
                            str40 = str94;
                            str93 = str93;
                            str41 = str95;
                            str80 = str96;
                            str42 = str91;
                            list12 = list29;
                            searchResultAdditionalScore9 = searchResultAdditionalScore3;
                            str38 = str44;
                            str88 = str43;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 6:
                            SearchResultAdditionalScore searchResultAdditionalScore12 = searchResultAdditionalScore9;
                            str24 = str56;
                            str31 = str90;
                            str45 = str91;
                            str33 = str92;
                            list8 = list26;
                            str46 = str93;
                            str47 = str94;
                            str48 = str95;
                            list13 = list27;
                            str49 = str96;
                            String str105 = (String) cVarB.y(serialDescriptor, 6, Y0.a, str86);
                            Unit unit8 = Unit.a;
                            str27 = str105;
                            i3 = i9 | 64;
                            str76 = str76;
                            searchResultAdditionalScore9 = searchResultAdditionalScore12;
                            str25 = str84;
                            str38 = str89;
                            str39 = str87;
                            searchResultDefaultResult4 = searchResultDefaultResult4;
                            i4 = i12;
                            str88 = str88;
                            list10 = list23;
                            list11 = list13;
                            str40 = str47;
                            str93 = str46;
                            str41 = str48;
                            str80 = str49;
                            str42 = str45;
                            list12 = list24;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 7:
                            SearchResultAdditionalScore searchResultAdditionalScore13 = searchResultAdditionalScore9;
                            String str106 = str76;
                            str24 = str56;
                            SearchResultDefaultResult searchResultDefaultResult5 = searchResultDefaultResult4;
                            str31 = str90;
                            str45 = str91;
                            str33 = str92;
                            list8 = list26;
                            str46 = str93;
                            str47 = str94;
                            str48 = str95;
                            str49 = str96;
                            String str107 = (String) cVarB.y(serialDescriptor, 7, Y0.a, str87);
                            int i18 = i9 | EnumC2825b.GCM_TAG_BITS_LENGTH;
                            Unit unit9 = Unit.a;
                            str39 = str107;
                            str76 = str106;
                            i3 = i18;
                            searchResultAdditionalScore9 = searchResultAdditionalScore13;
                            searchResultDefaultResult4 = searchResultDefaultResult5;
                            str25 = str84;
                            str27 = str86;
                            str38 = str89;
                            list11 = list27;
                            i4 = i12;
                            str88 = str88;
                            list10 = list23;
                            str40 = str47;
                            str93 = str46;
                            str41 = str48;
                            str80 = str49;
                            str42 = str45;
                            list12 = list24;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 8:
                            SearchResultAdditionalScore searchResultAdditionalScore14 = searchResultAdditionalScore9;
                            str50 = str76;
                            str24 = str56;
                            str31 = str90;
                            str45 = str91;
                            str33 = str92;
                            list8 = list26;
                            str46 = str93;
                            str47 = str94;
                            str48 = str95;
                            list14 = list27;
                            str49 = str96;
                            String str108 = (String) cVarB.y(serialDescriptor, 8, Y0.a, str88);
                            Unit unit10 = Unit.a;
                            i3 = i9 | 256;
                            searchResultAdditionalScore9 = searchResultAdditionalScore14;
                            searchResultDefaultResult4 = searchResultDefaultResult4;
                            str25 = str84;
                            str27 = str86;
                            str38 = str89;
                            str88 = str108;
                            str76 = str50;
                            list11 = list14;
                            i4 = i12;
                            list10 = list23;
                            str39 = str87;
                            str40 = str47;
                            str93 = str46;
                            str41 = str48;
                            str80 = str49;
                            str42 = str45;
                            list12 = list24;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 9:
                            str24 = str56;
                            str31 = str90;
                            str45 = str91;
                            str33 = str92;
                            list8 = list26;
                            str46 = str93;
                            str47 = str94;
                            str48 = str95;
                            list13 = list27;
                            str49 = str96;
                            strH3 = cVarB.h(serialDescriptor, 9);
                            Unit unit11 = Unit.a;
                            i3 = i9 | 512;
                            str76 = str76;
                            searchResultAdditionalScore9 = searchResultAdditionalScore9;
                            str25 = str84;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            searchResultDefaultResult4 = searchResultDefaultResult4;
                            i4 = i12;
                            list10 = list23;
                            list11 = list13;
                            str40 = str47;
                            str93 = str46;
                            str41 = str48;
                            str80 = str49;
                            str42 = str45;
                            list12 = list24;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 10:
                            str50 = str76;
                            str24 = str56;
                            SearchResultDefaultResult searchResultDefaultResult6 = searchResultDefaultResult4;
                            str45 = str91;
                            str33 = str92;
                            list8 = list26;
                            str46 = str93;
                            str47 = str94;
                            str48 = str95;
                            list14 = list27;
                            str49 = str96;
                            str31 = str90;
                            String str109 = (String) cVarB.y(serialDescriptor, 10, Y0.a, str89);
                            Unit unit12 = Unit.a;
                            i3 = i9 | 1024;
                            searchResultAdditionalScore9 = searchResultAdditionalScore9;
                            searchResultDefaultResult4 = searchResultDefaultResult6;
                            str25 = str84;
                            str27 = str86;
                            str38 = str109;
                            str76 = str50;
                            list11 = list14;
                            i4 = i12;
                            list10 = list23;
                            str39 = str87;
                            str40 = str47;
                            str93 = str46;
                            str41 = str48;
                            str80 = str49;
                            str42 = str45;
                            list12 = list24;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_UP_MAX_SIZE_FIELD_NUMBER /* 11 */:
                            String str110 = str76;
                            str24 = str56;
                            SearchResultDefaultResult searchResultDefaultResult7 = searchResultDefaultResult4;
                            str33 = str92;
                            list8 = list26;
                            str46 = str93;
                            str47 = str94;
                            str48 = str95;
                            str49 = str96;
                            str45 = str91;
                            String str111 = (String) cVarB.y(serialDescriptor, 11, Y0.a, str90);
                            Unit unit13 = Unit.a;
                            i3 = i9 | 2048;
                            str31 = str111;
                            str76 = str110;
                            searchResultAdditionalScore9 = searchResultAdditionalScore9;
                            searchResultDefaultResult4 = searchResultDefaultResult7;
                            str25 = str84;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            list11 = list27;
                            i4 = i12;
                            list10 = list23;
                            str40 = str47;
                            str93 = str46;
                            str41 = str48;
                            str80 = str49;
                            str42 = str45;
                            list12 = list24;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_BITRATE_FIELD_NUMBER /* 12 */:
                            String str112 = str76;
                            str24 = str56;
                            SearchResultDefaultResult searchResultDefaultResult8 = searchResultDefaultResult4;
                            list8 = list26;
                            str33 = str92;
                            String str113 = (String) cVarB.y(serialDescriptor, 12, Y0.a, str91);
                            Unit unit14 = Unit.a;
                            i3 = i9 | 4096;
                            searchResultAdditionalScore9 = searchResultAdditionalScore9;
                            searchResultDefaultResult4 = searchResultDefaultResult8;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str38 = str89;
                            str31 = str90;
                            list11 = list27;
                            i4 = i12;
                            list10 = list23;
                            str40 = str94;
                            str93 = str93;
                            str41 = str95;
                            str80 = str96;
                            str42 = str113;
                            str76 = str112;
                            str39 = str87;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.VIDEO_TRANSCODING_RESOLUTION_FIELD_NUMBER /* 13 */:
                            String str114 = str76;
                            str24 = str56;
                            list8 = list26;
                            str51 = str95;
                            str52 = str96;
                            SearchResultDefaultResult searchResultDefaultResult9 = searchResultDefaultResult4;
                            String str115 = (String) cVarB.y(serialDescriptor, 13, Y0.a, str92);
                            Unit unit15 = Unit.a;
                            i3 = i9 | 8192;
                            str33 = str115;
                            str76 = str114;
                            searchResultAdditionalScore9 = searchResultAdditionalScore9;
                            searchResultDefaultResult4 = searchResultDefaultResult9;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            list11 = list27;
                            i4 = i12;
                            list10 = list23;
                            str40 = str94;
                            str93 = str93;
                            str41 = str51;
                            str80 = str52;
                            str42 = str91;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case LocoGetConf.TrailerInfo.CONTENT_EXPIRE_TIME_FIELD_NUMBER /* 14 */:
                            searchResultAdditionalScore4 = searchResultAdditionalScore9;
                            str53 = str76;
                            str24 = str56;
                            str54 = str93;
                            str55 = str94;
                            str51 = str95;
                            list15 = list27;
                            str52 = str96;
                            list8 = list26;
                            List list30 = (List) cVarB.y(serialDescriptor, 14, cVarArr[14], list25);
                            i5 = i9 | Op.c.DELETED_ALL_CHAT_TYPE;
                            Unit unit16 = Unit.a;
                            list25 = list30;
                            i3 = i5;
                            str76 = str53;
                            searchResultAdditionalScore9 = searchResultAdditionalScore4;
                            list11 = list15;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str33 = str92;
                            str40 = str55;
                            str93 = str54;
                            i4 = i12;
                            list10 = list23;
                            str41 = str51;
                            str80 = str52;
                            str42 = str91;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 15:
                            searchResultAdditionalScore4 = searchResultAdditionalScore9;
                            str53 = str76;
                            str24 = str56;
                            String str116 = str93;
                            str55 = str94;
                            str51 = str95;
                            list15 = list27;
                            str52 = str96;
                            str54 = str116;
                            List list31 = (List) cVarB.y(serialDescriptor, 15, cVarArr[15], list26);
                            i5 = i9 | Op.c.OPENLINK_ILLEGAL_BLIND;
                            Unit unit17 = Unit.a;
                            list8 = list31;
                            i3 = i5;
                            str76 = str53;
                            searchResultAdditionalScore9 = searchResultAdditionalScore4;
                            list11 = list15;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str33 = str92;
                            str40 = str55;
                            str93 = str54;
                            i4 = i12;
                            list10 = list23;
                            str41 = str51;
                            str80 = str52;
                            str42 = str91;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 16:
                            searchResultAdditionalScore5 = searchResultAdditionalScore9;
                            String str117 = str76;
                            str24 = str56;
                            String str118 = (String) cVarB.y(serialDescriptor, 16, Y0.a, str93);
                            Unit unit18 = Unit.a;
                            i3 = i9 | 65536;
                            str41 = str95;
                            str76 = str117;
                            str80 = str96;
                            list11 = list27;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str93 = str118;
                            searchResultAdditionalScore9 = searchResultAdditionalScore5;
                            i4 = i12;
                            list10 = list23;
                            str38 = str89;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 17:
                            searchResultAdditionalScore5 = searchResultAdditionalScore9;
                            str24 = str56;
                            String str119 = (String) cVarB.y(serialDescriptor, 17, Y0.a, str94);
                            int i19 = i9 | 131072;
                            Unit unit19 = Unit.a;
                            i3 = i19;
                            str41 = str95;
                            str76 = str76;
                            str80 = str96;
                            list11 = list27;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str119;
                            searchResultAdditionalScore9 = searchResultAdditionalScore5;
                            i4 = i12;
                            list10 = list23;
                            str38 = str89;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 18:
                            SearchResultAdditionalScore searchResultAdditionalScore15 = searchResultAdditionalScore9;
                            String str120 = (String) cVarB.y(serialDescriptor, 18, Y0.a, str95);
                            int i20 = i9 | 262144;
                            Unit unit20 = Unit.a;
                            str41 = str120;
                            str24 = str56;
                            i3 = i20;
                            str76 = str76;
                            searchResultAdditionalScore9 = searchResultAdditionalScore15;
                            str80 = str96;
                            list11 = list27;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 19:
                            SearchResultAdditionalScore searchResultAdditionalScore16 = searchResultAdditionalScore9;
                            String str121 = str76;
                            List list32 = (List) cVarB.y(serialDescriptor, 19, cVarArr[19], list27);
                            int i21 = i9 | 524288;
                            Unit unit21 = Unit.a;
                            list11 = list32;
                            i3 = i21;
                            str24 = str56;
                            str76 = str121;
                            searchResultAdditionalScore9 = searchResultAdditionalScore16;
                            str80 = str96;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 20:
                            String str122 = str76;
                            String str123 = (String) cVarB.y(serialDescriptor, 20, Y0.a, str96);
                            int i22 = i9 | 1048576;
                            Unit unit22 = Unit.a;
                            str24 = str56;
                            i3 = i22;
                            searchResultAdditionalScore9 = searchResultAdditionalScore9;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str123;
                            str76 = str122;
                            i4 = i12;
                            list10 = list23;
                            str39 = str87;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 21:
                            searchResultAdditionalScore9 = (SearchResultAdditionalScore) cVarB.y(serialDescriptor, 21, SearchResultAdditionalScore.a.a, searchResultAdditionalScore9);
                            int i23 = i9 | 2097152;
                            Unit unit23 = Unit.a;
                            str24 = str56;
                            i3 = i23;
                            str76 = str76;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 22:
                            searchResultAdditionalScore6 = searchResultAdditionalScore9;
                            str78 = (String) cVarB.y(serialDescriptor, 22, Y0.a, str78);
                            i6 = i9 | 4194304;
                            Unit unit24 = Unit.a;
                            str24 = str56;
                            i3 = i6;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultAdditionalScore9 = searchResultAdditionalScore6;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 23:
                            searchResultAdditionalScore6 = searchResultAdditionalScore9;
                            searchResultGameStatus3 = (SearchResultGameStatus) cVarB.y(serialDescriptor, 23, SearchResultGameStatus.a.a, searchResultGameStatus3);
                            i6 = i9 | 8388608;
                            Unit unit25 = Unit.a;
                            str24 = str56;
                            i3 = i6;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultAdditionalScore9 = searchResultAdditionalScore6;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 24:
                            searchResultAdditionalScore6 = searchResultAdditionalScore9;
                            str79 = (String) cVarB.y(serialDescriptor, 24, Y0.a, str79);
                            i6 = i9 | 16777216;
                            Unit unit26 = Unit.a;
                            str24 = str56;
                            i3 = i6;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultAdditionalScore9 = searchResultAdditionalScore6;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 25:
                            searchResultAdditionalScore6 = searchResultAdditionalScore9;
                            list22 = (List) cVarB.y(serialDescriptor, 25, cVarArr[25], list22);
                            i6 = i9 | 33554432;
                            Unit unit27 = Unit.a;
                            str24 = str56;
                            i3 = i6;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultAdditionalScore9 = searchResultAdditionalScore6;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 26:
                            searchResultAdditionalScore7 = searchResultAdditionalScore9;
                            String str124 = (String) cVarB.y(serialDescriptor, 26, Y0.a, str81);
                            Unit unit28 = Unit.a;
                            str24 = str56;
                            i3 = i9 | 67108864;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            str81 = str124;
                            i4 = i12;
                            list10 = list23;
                            searchResultAdditionalScore9 = searchResultAdditionalScore7;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 27:
                            searchResultAdditionalScore6 = searchResultAdditionalScore9;
                            String str125 = (String) cVarB.y(serialDescriptor, 27, Y0.a, str56);
                            Unit unit29 = Unit.a;
                            str24 = str125;
                            i3 = i9 | 134217728;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultAdditionalScore9 = searchResultAdditionalScore6;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 28:
                            searchResultAdditionalScore7 = searchResultAdditionalScore9;
                            SearchResultCover searchResultCover4 = (SearchResultCover) cVarB.y(serialDescriptor, 28, SearchResultCover.a.a, searchResultCover3);
                            int i24 = i9 | Op.c.SECRET_CHAT_TYPE;
                            Unit unit30 = Unit.a;
                            str24 = str56;
                            i3 = i24;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultCover3 = searchResultCover4;
                            i4 = i12;
                            list10 = list23;
                            searchResultAdditionalScore9 = searchResultAdditionalScore7;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 29:
                            searchResultAdditionalScore7 = searchResultAdditionalScore9;
                            SearchResultDefaultResult searchResultDefaultResult10 = (SearchResultDefaultResult) cVarB.y(serialDescriptor, 29, SearchResultDefaultResult.a.a, searchResultDefaultResult4);
                            Unit unit31 = Unit.a;
                            str24 = str56;
                            i3 = i9 | 536870912;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultDefaultResult4 = searchResultDefaultResult10;
                            i4 = i12;
                            list10 = list23;
                            searchResultAdditionalScore9 = searchResultAdditionalScore7;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 30:
                            searchResultAdditionalScore7 = searchResultAdditionalScore9;
                            String str126 = (String) cVarB.y(serialDescriptor, 30, Y0.a, str77);
                            Unit unit32 = Unit.a;
                            str24 = str56;
                            i3 = i9 | 1073741824;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            str77 = str126;
                            i4 = i12;
                            list10 = list23;
                            searchResultAdditionalScore9 = searchResultAdditionalScore7;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 31:
                            searchResultAdditionalScore7 = searchResultAdditionalScore9;
                            String str127 = (String) cVarB.y(serialDescriptor, 31, Y0.a, str76);
                            Unit unit33 = Unit.a;
                            i3 = i9 | Integer.MIN_VALUE;
                            str24 = str56;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            str76 = str127;
                            i4 = i12;
                            list10 = list23;
                            searchResultAdditionalScore9 = searchResultAdditionalScore7;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 32:
                            searchResultAdditionalScore6 = searchResultAdditionalScore9;
                            JsonPrimitive jsonPrimitive3 = (JsonPrimitive) cVarB.y(serialDescriptor, 32, F.a, jsonPrimitive2);
                            i10 |= 1;
                            Unit unit34 = Unit.a;
                            str24 = str56;
                            jsonPrimitive2 = jsonPrimitive3;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            i3 = i9;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultAdditionalScore9 = searchResultAdditionalScore6;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        case 33:
                            searchResultAdditionalScore6 = searchResultAdditionalScore9;
                            jsonElement2 = (JsonElement) cVarB.y(serialDescriptor, 33, r.a, jsonElement2);
                            i10 |= 2;
                            Unit unit35 = Unit.a;
                            str24 = str56;
                            str25 = str84;
                            list12 = list24;
                            str27 = str86;
                            str39 = str87;
                            str38 = str89;
                            str31 = str90;
                            str42 = str91;
                            str33 = str92;
                            i3 = i9;
                            list8 = list26;
                            str40 = str94;
                            str41 = str95;
                            list11 = list27;
                            str80 = str96;
                            searchResultAdditionalScore9 = searchResultAdditionalScore6;
                            i4 = i12;
                            list10 = list23;
                            list24 = list12;
                            str87 = str39;
                            str89 = str38;
                            str91 = str42;
                            str94 = str40;
                            str56 = str24;
                            str95 = str41;
                            list26 = list8;
                            list27 = list11;
                            str92 = str33;
                            str90 = str31;
                            list23 = list10;
                            str86 = str27;
                            i9 = i3;
                            i12 = i4;
                            i7 = 3;
                            i8 = 5;
                            str84 = str25;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                str = str80;
                str2 = str83;
                str3 = str87;
                str4 = str77;
                list = list22;
                searchResultGameStatus = searchResultGameStatus3;
                str5 = str78;
                jsonElement = jsonElement2;
                str6 = str79;
                str7 = str95;
                str8 = str81;
                jsonPrimitive = jsonPrimitive2;
                searchResultCover = searchResultCover3;
                str9 = str91;
                str10 = str76;
                searchResultAdditionalScore = searchResultAdditionalScore9;
                list2 = list27;
                str11 = str56;
                str12 = str93;
                list3 = list26;
                searchResultDefaultResult = searchResultDefaultResult4;
                str13 = str92;
                str14 = str84;
                str15 = str90;
                str16 = str85;
                list4 = list23;
                str17 = str86;
                i = i9;
                str18 = strH3;
                str19 = str88;
                str20 = str82;
                list5 = list24;
                str21 = str89;
                list6 = list25;
                str22 = str94;
                i2 = i10;
            }
            String str128 = str;
            cVarB.c(serialDescriptor);
            return new SearchResultBody(i, i2, str2, str14, str20, list4, str16, list5, str17, str3, str19, str18, str21, str15, str9, str13, list6, list3, str12, str22, str7, list2, str128, searchResultAdditionalScore, str5, searchResultGameStatus, str6, list, str8, str11, searchResultCover, searchResultDefaultResult, str4, str10, jsonPrimitive, jsonElement, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, SearchResultBody value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            SearchResultBody.G(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = SearchResultBody.J;
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), kSerializer, Ny0.a.u(kSerializerArr[3]), Ny0.a.u(kSerializer), Ny0.a.u(kSerializerArr[5]), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), kSerializer, Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializerArr[14]), Ny0.a.u(kSerializerArr[15]), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(kSerializerArr[19]), Ny0.a.u(kSerializer), Ny0.a.u(SearchResultAdditionalScore.a.a), Ny0.a.u(kSerializer), Ny0.a.u(SearchResultGameStatus.a.a), Ny0.a.u(kSerializer), Ny0.a.u(kSerializerArr[25]), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(SearchResultCover.a.a), Ny0.a.u(SearchResultDefaultResult.a.a), Ny0.a.u(kSerializer), Ny0.a.u(kSerializer), Ny0.a.u(F.a), Ny0.a.u(r.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        KSerializer<Object> fVar = new f<>(SearchResultDescription.a.a);
        KSerializer<Object> fVar2 = new f<>(SearchResultImage.a.a);
        SearchResultWeatherInfo.a aVar = SearchResultWeatherInfo.a.a;
        J = new KSerializer[]{null, null, null, fVar, null, fVar2, null, null, null, null, null, null, null, null, new f<>(aVar), new f<>(aVar), null, null, null, new f<>(SearchResultGameResult.a.a), null, null, null, null, null, new f<>(SearchResultTeamInfo.a.a), null, null, null, null, null, null, null, null};
    }

    public SearchResultBody() {
        this((String) null, (String) null, (String) null, (List) null, (String) null, (List) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (List) null, (List) null, (String) null, (String) null, (String) null, (List) null, (String) null, (SearchResultAdditionalScore) null, (String) null, (SearchResultGameStatus) null, (String) null, (List) null, (String) null, (String) null, (SearchResultCover) null, (SearchResultDefaultResult) null, (String) null, (String) null, (JsonPrimitive) null, (JsonElement) null, -1, 3, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void G(SearchResultBody self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = J;
        if (output.o(serialDesc, 0) || self.defaultDescription != null) {
            output.z(serialDesc, 0, Y0.a, self.defaultDescription);
        }
        if (output.o(serialDesc, 1) || self.title != null) {
            output.z(serialDesc, 1, Y0.a, self.title);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.description, "")) {
            output.n(serialDesc, 2, self.description);
        }
        if (output.o(serialDesc, 3) || self.descriptions != null) {
            output.z(serialDesc, 3, pVarArr[3], self.descriptions);
        }
        if (output.o(serialDesc, 4) || self.imageUrl != null) {
            output.z(serialDesc, 4, Y0.a, self.imageUrl);
        }
        if (output.o(serialDesc, 5) || self.thumbnails != null) {
            output.z(serialDesc, 5, pVarArr[5], self.thumbnails);
        }
        if (output.o(serialDesc, 6) || self.w != null) {
            output.z(serialDesc, 6, Y0.a, self.w);
        }
        if (output.o(serialDesc, 7) || self.h != null) {
            output.z(serialDesc, 7, Y0.a, self.h);
        }
        if (output.o(serialDesc, 8) || self.link != null) {
            output.z(serialDesc, 8, Y0.a, self.link);
        }
        if (output.o(serialDesc, 9) || !Intrinsics.e(self.parameter, "")) {
            output.n(serialDesc, 9, self.parameter);
        }
        if (output.o(serialDesc, 10) || self.pTime != null) {
            output.z(serialDesc, 10, Y0.a, self.pTime);
        }
        if (output.o(serialDesc, 11) || self.badgeUrl != null) {
            output.z(serialDesc, 11, Y0.a, self.badgeUrl);
        }
        if (output.o(serialDesc, 12) || self.placeLabel != null) {
            output.z(serialDesc, 12, Y0.a, self.placeLabel);
        }
        if (output.o(serialDesc, 13) || self.time != null) {
            output.z(serialDesc, 13, Y0.a, self.time);
        }
        if (output.o(serialDesc, 14) || self.weatherMains != null) {
            output.z(serialDesc, 14, pVarArr[14], self.weatherMains);
        }
        if (output.o(serialDesc, 15) || self.weatherSubs != null) {
            output.z(serialDesc, 15, pVarArr[15], self.weatherSubs);
        }
        if (output.o(serialDesc, 16) || self.rank != null) {
            output.z(serialDesc, 16, Y0.a, self.rank);
        }
        if (output.o(serialDesc, 17) || self.star != null) {
            output.z(serialDesc, 17, Y0.a, self.star);
        }
        if (output.o(serialDesc, 18) || self.type != null) {
            output.z(serialDesc, 18, Y0.a, self.type);
        }
        if (output.o(serialDesc, 19) || self.gameResults != null) {
            output.z(serialDesc, 19, pVarArr[19], self.gameResults);
        }
        if (output.o(serialDesc, 20) || self.id != null) {
            output.z(serialDesc, 20, Y0.a, self.id);
        }
        if (output.o(serialDesc, 21) || self.additionalScore != null) {
            output.z(serialDesc, 21, SearchResultAdditionalScore.a.a, self.additionalScore);
        }
        if (output.o(serialDesc, 22) || self.code != null) {
            output.z(serialDesc, 22, Y0.a, self.code);
        }
        if (output.o(serialDesc, 23) || self.gameStatus != null) {
            output.z(serialDesc, 23, SearchResultGameStatus.a.a, self.gameStatus);
        }
        if (output.o(serialDesc, 24) || self.leagueCode != null) {
            output.z(serialDesc, 24, Y0.a, self.leagueCode);
        }
        if (output.o(serialDesc, 25) || self.teamInfos != null) {
            output.z(serialDesc, 25, pVarArr[25], self.teamInfos);
        }
        if (output.o(serialDesc, 26) || self.nineteen != null) {
            output.z(serialDesc, 26, Y0.a, self.nineteen);
        }
        if (output.o(serialDesc, 27) || self.percentage != null) {
            output.z(serialDesc, 27, Y0.a, self.percentage);
        }
        if (output.o(serialDesc, 28) || self.cover != null) {
            output.z(serialDesc, 28, SearchResultCover.a.a, self.cover);
        }
        if (output.o(serialDesc, 29) || self.defaultResult != null) {
            output.z(serialDesc, 29, SearchResultDefaultResult.a.a, self.defaultResult);
        }
        if (output.o(serialDesc, 30) || self.webPUrl != null) {
            output.z(serialDesc, 30, Y0.a, self.webPUrl);
        }
        if (output.o(serialDesc, 31) || self.linkCustomAndroid != null) {
            output.z(serialDesc, 31, Y0.a, self.linkCustomAndroid);
        }
        if (output.o(serialDesc, 32) || self.myId != null) {
            output.z(serialDesc, 32, F.a, self.myId);
        }
        if (!output.o(serialDesc, 33) && self.notRender == null) {
            return;
        }
        output.z(serialDesc, 33, r.a, self.notRender);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final List<SearchResultWeatherInfo> B() {
        return this.weatherMains;
    }

    public final List<SearchResultWeatherInfo> C() {
        return this.weatherSubs;
    }

    public final int D() {
        return j.c(this.w, 0);
    }

    public final boolean E() {
        String str = this.pTime;
        return !(str == null || StringsKt__StringsKt.z0(str));
    }

    public final void F(JsonPrimitive jsonPrimitive) {
        this.myId = jsonPrimitive;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: a */
    public String getLink() {
        return this.link + this.parameter;
    }

    @Override // qn.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getLinkCustomAndroid() {
        return this.linkCustomAndroid;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SearchResultAdditionalScore getAdditionalScore() {
        return this.additionalScore;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getBadgeUrl() {
        return this.badgeUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchResultBody)) {
            return false;
        }
        SearchResultBody searchResultBody = (SearchResultBody) other;
        return Intrinsics.e(this.defaultDescription, searchResultBody.defaultDescription) && Intrinsics.e(this.title, searchResultBody.title) && Intrinsics.e(this.description, searchResultBody.description) && Intrinsics.e(this.descriptions, searchResultBody.descriptions) && Intrinsics.e(this.imageUrl, searchResultBody.imageUrl) && Intrinsics.e(this.thumbnails, searchResultBody.thumbnails) && Intrinsics.e(this.w, searchResultBody.w) && Intrinsics.e(this.h, searchResultBody.h) && Intrinsics.e(this.link, searchResultBody.link) && Intrinsics.e(this.parameter, searchResultBody.parameter) && Intrinsics.e(this.pTime, searchResultBody.pTime) && Intrinsics.e(this.badgeUrl, searchResultBody.badgeUrl) && Intrinsics.e(this.placeLabel, searchResultBody.placeLabel) && Intrinsics.e(this.time, searchResultBody.time) && Intrinsics.e(this.weatherMains, searchResultBody.weatherMains) && Intrinsics.e(this.weatherSubs, searchResultBody.weatherSubs) && Intrinsics.e(this.rank, searchResultBody.rank) && Intrinsics.e(this.star, searchResultBody.star) && Intrinsics.e(this.type, searchResultBody.type) && Intrinsics.e(this.gameResults, searchResultBody.gameResults) && Intrinsics.e(this.id, searchResultBody.id) && Intrinsics.e(this.additionalScore, searchResultBody.additionalScore) && Intrinsics.e(this.code, searchResultBody.code) && Intrinsics.e(this.gameStatus, searchResultBody.gameStatus) && Intrinsics.e(this.leagueCode, searchResultBody.leagueCode) && Intrinsics.e(this.teamInfos, searchResultBody.teamInfos) && Intrinsics.e(this.nineteen, searchResultBody.nineteen) && Intrinsics.e(this.percentage, searchResultBody.percentage) && Intrinsics.e(this.cover, searchResultBody.cover) && Intrinsics.e(this.defaultResult, searchResultBody.defaultResult) && Intrinsics.e(this.webPUrl, searchResultBody.webPUrl) && Intrinsics.e(this.linkCustomAndroid, searchResultBody.linkCustomAndroid) && Intrinsics.e(this.myId, searchResultBody.myId) && Intrinsics.e(this.notRender, searchResultBody.notRender);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final SearchResultCover getCover() {
        return this.cover;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDefaultDescription() {
        return this.defaultDescription;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final SearchResultDefaultResult getDefaultResult() {
        return this.defaultResult;
    }

    public int hashCode() {
        String str = this.defaultDescription;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.description.hashCode()) * 31;
        List<SearchResultDescription> list = this.descriptions;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.imageUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<SearchResultImage> list2 = this.thumbnails;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.w;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.h;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.link;
        int iHashCode8 = (((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.parameter.hashCode()) * 31;
        String str7 = this.pTime;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.badgeUrl;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.placeLabel;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.time;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<SearchResultWeatherInfo> list3 = this.weatherMains;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<SearchResultWeatherInfo> list4 = this.weatherSubs;
        int iHashCode14 = (iHashCode13 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str11 = this.rank;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.star;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.type;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<SearchResultGameResult> list5 = this.gameResults;
        int iHashCode18 = (iHashCode17 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str14 = this.id;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        SearchResultAdditionalScore searchResultAdditionalScore = this.additionalScore;
        int iHashCode20 = (iHashCode19 + (searchResultAdditionalScore == null ? 0 : searchResultAdditionalScore.hashCode())) * 31;
        String str15 = this.code;
        int iHashCode21 = (iHashCode20 + (str15 == null ? 0 : str15.hashCode())) * 31;
        SearchResultGameStatus searchResultGameStatus = this.gameStatus;
        int iHashCode22 = (iHashCode21 + (searchResultGameStatus == null ? 0 : searchResultGameStatus.hashCode())) * 31;
        String str16 = this.leagueCode;
        int iHashCode23 = (iHashCode22 + (str16 == null ? 0 : str16.hashCode())) * 31;
        List<SearchResultTeamInfo> list6 = this.teamInfos;
        int iHashCode24 = (iHashCode23 + (list6 == null ? 0 : list6.hashCode())) * 31;
        String str17 = this.nineteen;
        int iHashCode25 = (iHashCode24 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.percentage;
        int iHashCode26 = (iHashCode25 + (str18 == null ? 0 : str18.hashCode())) * 31;
        SearchResultCover searchResultCover = this.cover;
        int iHashCode27 = (iHashCode26 + (searchResultCover == null ? 0 : searchResultCover.hashCode())) * 31;
        SearchResultDefaultResult searchResultDefaultResult = this.defaultResult;
        int iHashCode28 = (iHashCode27 + (searchResultDefaultResult == null ? 0 : searchResultDefaultResult.hashCode())) * 31;
        String str19 = this.webPUrl;
        int iHashCode29 = (iHashCode28 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.linkCustomAndroid;
        int iHashCode30 = (iHashCode29 + (str20 == null ? 0 : str20.hashCode())) * 31;
        JsonPrimitive jsonPrimitive = this.myId;
        int iHashCode31 = (iHashCode30 + (jsonPrimitive == null ? 0 : jsonPrimitive.hashCode())) * 31;
        JsonElement jsonElement = this.notRender;
        return iHashCode31 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<SearchResultDescription> j() {
        return this.descriptions;
    }

    public final List<SearchResultGameResult> k() {
        return this.gameResults;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final SearchResultGameStatus getGameStatus() {
        return this.gameStatus;
    }

    public final int m() {
        return j.c(this.h, 0);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getLeagueCode() {
        return this.leagueCode;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final JsonPrimitive getMyId() {
        return this.myId;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getNineteen() {
        return this.nineteen;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getPlaceLabel() {
        return this.placeLabel;
    }

    public final int t() {
        return j.c(this.pTime, 0);
    }

    public String toString() {
        return "SearchResultBody(defaultDescription=" + this.defaultDescription + ", title=" + this.title + ", description=" + this.description + ", descriptions=" + this.descriptions + ", imageUrl=" + this.imageUrl + ", thumbnails=" + this.thumbnails + ", w=" + this.w + ", h=" + this.h + ", link=" + this.link + ", parameter=" + this.parameter + ", pTime=" + this.pTime + ", badgeUrl=" + this.badgeUrl + ", placeLabel=" + this.placeLabel + ", time=" + this.time + ", weatherMains=" + this.weatherMains + ", weatherSubs=" + this.weatherSubs + ", rank=" + this.rank + ", star=" + this.star + ", type=" + this.type + ", gameResults=" + this.gameResults + ", id=" + this.id + ", additionalScore=" + this.additionalScore + ", code=" + this.code + ", gameStatus=" + this.gameStatus + ", leagueCode=" + this.leagueCode + ", teamInfos=" + this.teamInfos + ", nineteen=" + this.nineteen + ", percentage=" + this.percentage + ", cover=" + this.cover + ", defaultResult=" + this.defaultResult + ", webPUrl=" + this.webPUrl + ", linkCustomAndroid=" + this.linkCustomAndroid + ", myId=" + this.myId + ", notRender=" + this.notRender + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getRank() {
        return this.rank;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getStar() {
        return this.star;
    }

    public final List<SearchResultTeamInfo> w() {
        return this.teamInfos;
    }

    public final List<SearchResultImage> x() {
        return this.thumbnails;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public /* synthetic */ SearchResultBody(int i, int i2, String str, String str2, String str3, List list, String str4, List list2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List list3, List list4, String str13, String str14, String str15, List list5, String str16, SearchResultAdditionalScore searchResultAdditionalScore, String str17, SearchResultGameStatus searchResultGameStatus, String str18, List list6, String str19, String str20, SearchResultCover searchResultCover, SearchResultDefaultResult searchResultDefaultResult, String str21, String str22, JsonPrimitive jsonPrimitive, JsonElement jsonElement, T0 t0) {
        if ((i & 1) == 0) {
            this.defaultDescription = null;
        } else {
            this.defaultDescription = str;
        }
        if ((i & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i & 4) == 0) {
            this.description = "";
        } else {
            this.description = str3;
        }
        if ((i & 8) == 0) {
            this.descriptions = null;
        } else {
            this.descriptions = list;
        }
        if ((i & 16) == 0) {
            this.imageUrl = null;
        } else {
            this.imageUrl = str4;
        }
        if ((i & 32) == 0) {
            this.thumbnails = null;
        } else {
            this.thumbnails = list2;
        }
        if ((i & 64) == 0) {
            this.w = null;
        } else {
            this.w = str5;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.h = null;
        } else {
            this.h = str6;
        }
        if ((i & 256) == 0) {
            this.link = null;
        } else {
            this.link = str7;
        }
        if ((i & 512) == 0) {
            this.parameter = "";
        } else {
            this.parameter = str8;
        }
        if ((i & 1024) == 0) {
            this.pTime = null;
        } else {
            this.pTime = str9;
        }
        if ((i & 2048) == 0) {
            this.badgeUrl = null;
        } else {
            this.badgeUrl = str10;
        }
        if ((i & 4096) == 0) {
            this.placeLabel = null;
        } else {
            this.placeLabel = str11;
        }
        if ((i & 8192) == 0) {
            this.time = null;
        } else {
            this.time = str12;
        }
        if ((i & Op.c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.weatherMains = null;
        } else {
            this.weatherMains = list3;
        }
        if ((32768 & i) == 0) {
            this.weatherSubs = null;
        } else {
            this.weatherSubs = list4;
        }
        if ((65536 & i) == 0) {
            this.rank = null;
        } else {
            this.rank = str13;
        }
        if ((131072 & i) == 0) {
            this.star = null;
        } else {
            this.star = str14;
        }
        if ((262144 & i) == 0) {
            this.type = null;
        } else {
            this.type = str15;
        }
        if ((524288 & i) == 0) {
            this.gameResults = null;
        } else {
            this.gameResults = list5;
        }
        if ((1048576 & i) == 0) {
            this.id = null;
        } else {
            this.id = str16;
        }
        if ((2097152 & i) == 0) {
            this.additionalScore = null;
        } else {
            this.additionalScore = searchResultAdditionalScore;
        }
        if ((4194304 & i) == 0) {
            this.code = null;
        } else {
            this.code = str17;
        }
        if ((8388608 & i) == 0) {
            this.gameStatus = null;
        } else {
            this.gameStatus = searchResultGameStatus;
        }
        if ((16777216 & i) == 0) {
            this.leagueCode = null;
        } else {
            this.leagueCode = str18;
        }
        if ((33554432 & i) == 0) {
            this.teamInfos = null;
        } else {
            this.teamInfos = list6;
        }
        if ((67108864 & i) == 0) {
            this.nineteen = null;
        } else {
            this.nineteen = str19;
        }
        if ((134217728 & i) == 0) {
            this.percentage = null;
        } else {
            this.percentage = str20;
        }
        if ((268435456 & i) == 0) {
            this.cover = null;
        } else {
            this.cover = searchResultCover;
        }
        if ((536870912 & i) == 0) {
            this.defaultResult = null;
        } else {
            this.defaultResult = searchResultDefaultResult;
        }
        if ((1073741824 & i) == 0) {
            this.webPUrl = null;
        } else {
            this.webPUrl = str21;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.linkCustomAndroid = null;
        } else {
            this.linkCustomAndroid = str22;
        }
        if ((i2 & 1) == 0) {
            this.myId = null;
        } else {
            this.myId = jsonPrimitive;
        }
        if ((i2 & 2) == 0) {
            this.notRender = null;
        } else {
            this.notRender = jsonElement;
        }
    }

    public SearchResultBody(String str, String str2, String str3, List<SearchResultDescription> list, String str4, List<SearchResultImage> list2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List<SearchResultWeatherInfo> list3, List<SearchResultWeatherInfo> list4, String str13, String str14, String str15, List<SearchResultGameResult> list5, String str16, SearchResultAdditionalScore searchResultAdditionalScore, String str17, SearchResultGameStatus searchResultGameStatus, String str18, List<SearchResultTeamInfo> list6, String str19, String str20, SearchResultCover searchResultCover, SearchResultDefaultResult searchResultDefaultResult, String str21, String str22, JsonPrimitive jsonPrimitive, JsonElement jsonElement) {
        Intrinsics.j(str3, "description");
        Intrinsics.j(str8, "parameter");
        this.defaultDescription = str;
        this.title = str2;
        this.description = str3;
        this.descriptions = list;
        this.imageUrl = str4;
        this.thumbnails = list2;
        this.w = str5;
        this.h = str6;
        this.link = str7;
        this.parameter = str8;
        this.pTime = str9;
        this.badgeUrl = str10;
        this.placeLabel = str11;
        this.time = str12;
        this.weatherMains = list3;
        this.weatherSubs = list4;
        this.rank = str13;
        this.star = str14;
        this.type = str15;
        this.gameResults = list5;
        this.id = str16;
        this.additionalScore = searchResultAdditionalScore;
        this.code = str17;
        this.gameStatus = searchResultGameStatus;
        this.leagueCode = str18;
        this.teamInfos = list6;
        this.nineteen = str19;
        this.percentage = str20;
        this.cover = searchResultCover;
        this.defaultResult = searchResultDefaultResult;
        this.webPUrl = str21;
        this.linkCustomAndroid = str22;
        this.myId = jsonPrimitive;
        this.notRender = jsonElement;
    }

    public /* synthetic */ SearchResultBody(String str, String str2, String str3, List list, String str4, List list2, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, List list3, List list4, String str13, String str14, String str15, List list5, String str16, SearchResultAdditionalScore searchResultAdditionalScore, String str17, SearchResultGameStatus searchResultGameStatus, String str18, List list6, String str19, String str20, SearchResultCover searchResultCover, SearchResultDefaultResult searchResultDefaultResult, String str21, String str22, JsonPrimitive jsonPrimitive, JsonElement jsonElement, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : list2, (i & 64) != 0 ? null : str5, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str6, (i & 256) != 0 ? null : str7, (i & 512) == 0 ? str8 : "", (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : str12, (i & Op.c.DELETED_ALL_CHAT_TYPE) != 0 ? null : list3, (i & Op.c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : list4, (i & 65536) != 0 ? null : str13, (i & 131072) != 0 ? null : str14, (i & 262144) != 0 ? null : str15, (i & 524288) != 0 ? null : list5, (i & 1048576) != 0 ? null : str16, (i & 2097152) != 0 ? null : searchResultAdditionalScore, (i & 4194304) != 0 ? null : str17, (i & 8388608) != 0 ? null : searchResultGameStatus, (i & 16777216) != 0 ? null : str18, (i & 33554432) != 0 ? null : list6, (i & 67108864) != 0 ? null : str19, (i & 134217728) != 0 ? null : str20, (i & Op.c.SECRET_CHAT_TYPE) != 0 ? null : searchResultCover, (i & 536870912) != 0 ? null : searchResultDefaultResult, (i & 1073741824) != 0 ? null : str21, (i & Integer.MIN_VALUE) != 0 ? null : str22, (i2 & 1) != 0 ? null : jsonPrimitive, (i2 & 2) != 0 ? null : jsonElement);
    }
}
