<h1>InputStreamParser - last looked at Fri Oct 01 11:54:50 BST 2004 </h1>
<p>
THIS IS VERY OLD CODE FROM BEFORE 2005 AND HAS NOT BEEN LOOKED AT SINCE!
</p>
<!-- ========= START OF TOP NAVBAR ======= -->
<a name="navbar_top"><!-- --></a>
<a href="#skip-navbar_top" title="Skip navigation links"></a>
<table border="0" width="100%" cellpadding="1" cellspacing="0" summary="">
<tbody><tr>
<td colspan="3" bgcolor="#EEEEFF" class="NavBarCell1">
<a name="navbar_top_firstrow"><!-- --></a>
<table border="0" cellpadding="0" cellspacing="3" summary="">
  <tbody><tr align="center" valign="top">
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/package-summary.html"><font class="NavBarFont1"><b>Package</b></font></a>&nbsp;</td>
  <td bgcolor="#FFFFFF" class="NavBarCell1Rev"> &nbsp;<font class="NavBarFont1Rev"><b>Class</b></font>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/package-tree.html"><font class="NavBarFont1"><b>Tree</b></font></a>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/deprecated-list.html"><font class="NavBarFont1"><b>Deprecated</b></font></a>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/index-all.html"><font class="NavBarFont1"><b>Index</b></font></a>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/help-doc.html"><font class="NavBarFont1"><b>Help</b></font></a>&nbsp;</td>
  </tr>
</tbody></table>
</td>
<td align="right" valign="top" rowspan="3"><em>
</em>
</td>
</tr>

<tr>
<td bgcolor="white" class="NavBarCell2"><font size="-2">
&nbsp;PREV CLASS&nbsp;
&nbsp;<a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream"><b>NEXT CLASS</b></a></font></td>
<td bgcolor="white" class="NavBarCell2"><font size="-2">
  <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/index.html" target="_top"><b>FRAMES</b></a>  &nbsp;
&nbsp;<a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html" target="_top"><b>NO FRAMES</b></a>  &nbsp;
&nbsp;<script type="text/javascript">
  <!--
  if(window==top) {
    document.writeln('<A HREF="../../../../../allclasses-noframe.html"><B>All Classes</B></A>');
  }
  //-->
</script>
<noscript>
  <A HREF="../../../../../allclasses-noframe.html"><B>All Classes</B></A>
</noscript>

</font></td>
</tr>
<tr>
<td valign="top" class="NavBarCell3"><font size="-2">
  SUMMARY:&nbsp;NESTED&nbsp;|&nbsp;FIELD&nbsp;|&nbsp;<a href="#constructor_summary">CONSTR</a>&nbsp;|&nbsp;<a href="#method_summary">METHOD</a></font></td>
<td valign="top" class="NavBarCell3"><font size="-2">
DETAIL:&nbsp;FIELD&nbsp;|&nbsp;<a href="#constructor_detail">CONSTR</a>&nbsp;|&nbsp;<a href="#method_detail">METHOD</a></font></td>
</tr>
</tbody></table>
<a name="skip-navbar_top"></a>
<!-- ========= END OF TOP NAVBAR ========= -->

<hr>
<!-- ======== START OF CLASS DATA ======== -->
<h2>
<font size="-1">
com.nexusalpha.utility.io.stream</font>
<br>
Class InputStreamParser</h2>
<pre>java.lang.Object
  <img src="InputStreamParser_data/inherit.gif" alt="extended by"><b>com.nexusalpha.utility.io.stream.InputStreamParser</b>
</pre>
<hr>
<dl>
<dt>public class <b>InputStreamParser</b></dt><dt>extends java.lang.Object</dt></dl>

<p>
For parsing input streams and feeding the results into output streams, arrays or strings.

 <b>Author:</b> Tom de Havas
 </p><p>
 </p><h2>General Information</h2>

 <h3>Recent Changes</h3>
 <p>
 The last changes were made some time before 2005
 </p><p>

 The addition of readPositionStore() and readPositionRestore() methods allow for re-parsing a stream.
 <p>
 The addition of the 'compareAbbreveatedNextByteSequence' provides significant support for situations where
 byte sequences in an incoming stream can be abbreviated such as an enquiry from and SMS phone. E.g. Roch instead
 of rochester.
 </p><p>
 Case insensitivity has now been added. This is off by default but can be switched on and off via two methods. It
 effects all methods that compare bytes.
 </p><p>
 getLengthOfRead provides an indication of the number of bytes read so far.
 </p><p>
 The "match" methods have been depreciated to be replaced by the "compareNext" methods which do the same job but
 are a little more flexable. They return -1 when no match is found. The "match" methods used to throw an
 InputStreamParserException. This is now reserved for buffer overflows only.
 </p><p>
 You can now determine the buffer size in the constructor. It used to be 1024 by default. Pass in 10 to get a
 buffer of 1024.
 </p><p>
 There were a couple of methods that broke the naming conventions, these have been renamed.
 </p><p>
 There are methods to detect an end of stream before it happens, these should now be used rather than allowing
 an EOFException to be thrown.
 When match methods
 </p><p>

 </p><h3>Description</h3>
 If you have an input stream and need to process the bytes coming in then this class provides the support you need.
 This class is ideal for extracting data from an input stream. The extracted data can be provided in byte arrays or
 or fed to any output stream or provided as strings.
 It can be used simply to extract bytes between two given delemiters, read simple
 record formats or it can serve to interpret far more complex syntaxes.
 Often you will be looking for a certain byte sequence or byte or reading to some other
 byte sequence or byte. Perhaps looking for one of a number of possible byte sequences.
 Bytes or byte sequences can be passed in as chars or strings making it very simple.
 This class provides you with an
 easy to use and very comprehensive set of methods that allow you to intelligently handle an incoming stream.
 You can use this class to extract data from almost any format you care to mention.
 <p>
 Look at InputStreamParserTests.java to see examples of the use of this class.
 </p><p>
 No provision is made in this class for going backwards on a stream, there is no 'seek' or push back operation as
 yet but it is intended to add such facilities at a later date.
 </p><p>
 </p><h3>Features</h3>
 <li>Highly orthogonal method set.
 </li><li>Methods optimised for both complex and simple cases.
 </li>
 <br><h3>Typical Applications</h3>
 <li>Extracting data from a communication stream or redirecting it
 </li><li>Extracting string between given delemiters e.g. [connect 2400]
 </li><li>Extracting a value for a given field e.g. [User]="Jimbo Bimbo"
 </li><li>Recieving data from radio transmissions where a stream of data might be interupted
 </li><li>Redirecting streams to appropriate handlers based on content
 </li><li>Simple extraction of data send between given bytes or byte sequences
 </li><li>Directing action to be taken based on recieved byte sequences
 </li><li>Simple reading of comma seperated variable files
 </li><li>Reading most formats of file or data stream
 </li>
 <br><h2>Functionality</h2>
 <listing> parse.ignoreUntilByte()
 parse.ignoreUntilByteSequence()
 parse.ignoreWhileByte()
 parse.ignoreWhileNotByte()
 parse.compareNextByte()
 parse.compareNextByteSequence()
 parse.compareAbbreviatedNextByteSequence()
 parse.takeUntilByte()
 parse.takeUntilByteSequence()
 parse.takeUntilEndOfStream()
 parse.takeWhileByte()
 parse.takeWhileNotByte()
 parse.takeLength()
 parse.ignoreLength()
 parse.stringUntilByte()
 parse.stringUntilByteSequence()
 parse.stringWhileByte()
 parse.stringWhileNotByte()
 parse.stringLength()
 parse.readByte()
 </listing>
 <p>
 Primary methods can be divided into 'Take', 'Ignore' and 'Compare' methods.
 All the 'take' methods are mirrored by 'string' methods that do the same thing but rather then putting the
 results into an array or a stream. The results are returned as a string.
 </p><p>
 </p><li>'Take' methods, take bytes while or until a contition is met, putting them into the given array or stream.
 </li><li>'String' methods, take bytes while or until a contition is met, returning them as a string.
 </li><li>'Ignore' methods, ignore/skip bytes while or until a condition is met.
 </li><li>'Compare' methods, skip bytes provided they match one of a number of given byte sequences or byte sets.
 </li>
 <p>
 The conditions to be met are typically those below but readers should look at the comments for each method
 to fully appreciate what that method can do.
 </p><p>
 Byte sequences or single bytes can be passed in as strings and chars if
 prefered, in all the conditions below. It is often more useful that way.
 </p><p>
 </p><li>'UntilByteSequence' will read or ignore bytes until (up to) one of a number of given byte sequences. The
 recognised byte sequence is discarded.
 </li><li>'UntilByte' will read or ignore bytes until (up to) one of a number of given byte values.
 </li><li>'UntilEndOfStream' will read bytes until end of file. There is no ignoreUntilEndOfStream
 </li><li>'WhileByte' will read or ignore bytes while they are one of a number of given byte values.
 </li><li>'WhileNotByte' will read or ignore bytes while they are NOT one of a number of given byte values.
 </li><li>'Length' will read or ignore some length of bytes
 </li>
 <p>
 NOTE: Where a number of possible bytes or byte sequences are passed into a method in an array for matching or as
 part of the 'Until' condition then the index of the one used is returned. The index returned can be used in the
 original array to find the byte or byte sequence or can be used in a switch statement. -1 is returned if no match
 was found.
 </p><p>
 NOTE: All 'Until' methods dispose of the byte or sequence when they find it e.g. takeUntilByte will return having
 thrown away the byte it was able to match.
 </p><h3>Protocol</h3>
 Once the constructor has been called and a input stream reference passed in then any other method may be called
 at any point. The constructor also takes a parameter powerOfTwoBufferSize this will allow the parser to have a
 buffer of size 2 to the power of the number passed in. Thus if you pass in 8 you will get a buffer of 256. You
 should not do anything that would return a string larger then 255 characters on any string method. Also you must not
 look for any byte sequence longer than 255 characters or the buffer will overflow. If you need a bigger buffer,
 pass in a bigger number!

 Three exceptions can be thrown.

 InputStreamParserException - This is thrown when there is an irrecoverable error
 in the operation of the Input Stream Parser. Usually a buffer overflow.

 EOFException - This is thrown by this class when an end of stream is reached unexpectedly normally
 the compareNextEndOfStream methode can be used to avoid this.

 IOException - is passed straight through.

 There is currently no provision for any kind of time out. The user must therfore time out on their own
 thread if they are concerned about this.

 <p>
 <br></p><h2>Reliability</h2>
 <br><h3>Testing</h3>
 See the test class.
 <br><h3>Internal Failure Effects</h3>
 There are no known internal falures.
 <br><h3>External Failure Immunity</h3>
 Supplying incorrect parameter values will usually lead to an exception sooner or later.
 Direct accessing the stream passed into InputStreamParser WILL cause problems. InputStreamParser has its own
 internal buffer so you will lose characters by bypassing it. Also EndOfStream on the stream is not necessarily
 the same as EndOfStream on the InputStreamParser. This is of corse to the buffering of characters.
 <p>
 </p><li>where an array is passed in, in a take method, if it does not contain sufficient space an exception will be
 thrown.
 </li><li>where an sequence was not found or matched an exception will be thrown.
 </li>
 <p>
 <br></p><h2>Application</h2>
 <br><h3>Warnings</h3>
 If you mess with the input stream outside of this object it may cause problems, as the object may buffer bytes read
 from the stream, from time to time. These bytes will be read in when the next method is called and will disrupt
 the stream.
 <p>
 If you are expecting one of say 6000 possible byte sequences held in a database, it would not be a good idea to
 create an array of these and pass them into one of this classes methods.
 Although it could be done, ask yourself whether you could not, with the addition of a delemiter, read the
 sequence until the delemiter and then allow the database to do the comparison work.
 </p><p>
 Be aware that the 'UntilByteSequence' and 'UntilByte' will throw away the terminating sequence or terminating
 byte when they find it.
 If you want to do 'UntilByte' but preserve the terminating byte in the stream then use a 'WhileNot' method instead.
 When a 'WhileNot' method finds a terminating byte it leaves it in the stream.
 </p><p>
 When using this on top of an InputStream you may need to provide some sort of timeout or it can wait forever.
 </p><p>
 If you have a couple of sequences you are looking for then the methods will always look through trying to
 match the sequences provided in the order they were provided. e.g. 'CATERPILLAR' 'CAT' will return which ever is
 first in the UntilByteSequence array when the word 'CATERPILLER' is in the stream.
 </p><p>
 <br></p><h3>Efficiency</h3>
 Currently this class has not been optimised for efficiency. Where you pass in a single terminating sequence it
 simply puts it into the first eliment of an array of terminating sequences and calls the method that handles
 multiple terminating sequences. This is not a huge overhead and will be improved in the future.

 <br><h2>Application Examples</h2>
 <br><h3>Reading CSV, HTTP and XML files</h3>
 An example of XML, HTTP and CSV parsing is given in 'InputStreamParserTests.java' There is also a file of test
 data for it to read.
<p>

</p><p>
</p><hr>

<p>
<!-- ======== NESTED CLASS SUMMARY ======== -->


<!-- =========== FIELD SUMMARY =========== -->


<!-- ======== CONSTRUCTOR SUMMARY ======== -->

<a name="constructor_summary"><!-- --></a>
</p><table border="1" width="100%" cellpadding="3" cellspacing="0" summary="">
<tbody><tr bgcolor="#CCCCFF" class="TableHeadingColor">
<td colspan="2"><font size="+2">
<b>Constructor Summary</b></font></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#InputStreamParser(java.io.InputStream,%20int)">InputStreamParser</a></b>(java.io.InputStream&nbsp;stream,
                  int&nbsp;powerOfTwoBufferSize)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Constructor</td>
</tr>
</tbody></table>
&nbsp;
<!-- ========== METHOD SUMMARY =========== -->

<a name="method_summary"><!-- --></a>
<table border="1" width="100%" cellpadding="3" cellspacing="0" summary="">
<tbody><tr bgcolor="#CCCCFF" class="TableHeadingColor">
<td colspan="2"><font size="+2">
<b>Method Summary</b></font></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int[]</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareAbbreviatedNextByteSequence(byte[][],%20byte[],%20boolean)">compareAbbreviatedNextByteSequence</a></b>(byte[][]&nbsp;matchSequence,
                                   byte[]&nbsp;abbreviators,
                                   boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int[]</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareAbbreviatedNextByteSequence(byte[],%20byte[],%20boolean)">compareAbbreviatedNextByteSequence</a></b>(byte[]&nbsp;matchSequence,
                                   byte[]&nbsp;abbreviators,
                                   boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int[]</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareAbbreviatedNextByteSequence(java.lang.String[],%20java.lang.String,%20boolean)">compareAbbreviatedNextByteSequence</a></b>(java.lang.String[]&nbsp;matchSequence,
                                   java.lang.String&nbsp;abbreviators,
                                   boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int[]</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareAbbreviatedNextByteSequence(java.lang.String,%20java.lang.String,%20boolean)">compareAbbreviatedNextByteSequence</a></b>(java.lang.String&nbsp;matchSequence,
                                   java.lang.String&nbsp;abbreviators,
                                   boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Looks ahead 
into the stream to see if the first bytes in the stream can be 
identified as an abbreviation for
 or full match for one of the given byte sequences.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByte(byte[],%20boolean)">compareNextByte</a></b>(byte[]&nbsp;matchByte,
                boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByte(byte,%20boolean)">compareNextByte</a></b>(byte&nbsp;compareNextByte,
                boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByte(char,%20boolean)">compareNextByte</a></b>(char&nbsp;compareNextByte,
                boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Looks ahead 
into the stream to see if the first byte in the stream will match one of
 the given bytes or
 a single given byte.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByte(java.lang.String,%20boolean)">compareNextByte</a></b>(java.lang.String&nbsp;compareNextByte,
                boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByteSequence(byte[][],%20boolean)">compareNextByteSequence</a></b>(byte[][]&nbsp;matchSequence,
                        boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByteSequence(byte[],%20boolean)">compareNextByteSequence</a></b>(byte[]&nbsp;compareNextByteSequence,
                        boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByteSequence(java.lang.String[],%20boolean)">compareNextByteSequence</a></b>(java.lang.String[]&nbsp;compareNextByteSequence,
                        boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextByteSequence(java.lang.String,%20boolean)">compareNextByteSequence</a></b>(java.lang.String&nbsp;compareNextByteSequence,
                        boolean&nbsp;ClearMatch)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Looks ahead 
into the stream to see if the first bytes in the stream will match one 
of the given byte sequences or
 a single given byte sequence.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;boolean</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#compareNextEndOfStream()">compareNextEndOfStream</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Looks ahead 
into the stream to see if we are at the end of the stream.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#getReadLength()">getReadLength</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;This method will return the number of bytes
 that have been read.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#getTakenLength()">getTakenLength</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Where one of
 the 'take' methods of this class has been called, this method will 
return the number of bytes
 that were taken.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#getWhichByteOrSequence()">getWhichByteOrSequence</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Where 'match' or 'until' methods were called.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreLength(int)">ignoreLength</a></b>(int&nbsp;ignoreLength)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Ignores the given number bytes from a stream.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByte(byte)">ignoreUntilByte</a></b>(byte&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByte(byte[])">ignoreUntilByte</a></b>(byte[]&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByte(char)">ignoreUntilByte</a></b>(char&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Ignores bytes from a stream until a certain byte is found.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByte(java.lang.String)">ignoreUntilByte</a></b>(java.lang.String&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByteSequence(byte[])">ignoreUntilByteSequence</a></b>(byte[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByteSequence(byte[][])">ignoreUntilByteSequence</a></b>(byte[][]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByteSequence(java.lang.String)">ignoreUntilByteSequence</a></b>(java.lang.String&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Ignores bytes from a stream until a certain byte sequence is found.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreUntilByteSequence(java.lang.String[])">ignoreUntilByteSequence</a></b>(java.lang.String[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileByte(byte)">ignoreWhileByte</a></b>(byte&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileByte(byte[])">ignoreWhileByte</a></b>(byte[]&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileByte(char)">ignoreWhileByte</a></b>(char&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Ignores 
bytes from a stream while its bytes are one of a set of given bytes.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileByte(java.lang.String)">ignoreWhileByte</a></b>(java.lang.String&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileNotByte(byte)">ignoreWhileNotByte</a></b>(byte&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileNotByte(byte[])">ignoreWhileNotByte</a></b>(byte[]&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileNotByte(char)">ignoreWhileNotByte</a></b>(char&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Ignores 
bytes from a stream while its bytes are NOT one of a set of given bytes.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#ignoreWhileNotByte(java.lang.String)">ignoreWhileNotByte</a></b>(java.lang.String&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByte(byte)">matchByte</a></b>(byte&nbsp;matchByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByte(byte[])">matchByte</a></b>(byte[]&nbsp;matchByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByte( matchByte, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByte(char)">matchByte</a></b>(char&nbsp;matchByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByte( matchByte, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByte(java.lang.String)">matchByte</a></b>(java.lang.String&nbsp;matchByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByteSequence(byte[])">matchByteSequence</a></b>(byte[]&nbsp;matchByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByteSequence(byte[][])">matchByteSequence</a></b>(byte[][]&nbsp;matchByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByteSequence(java.lang.String)">matchByteSequence</a></b>(java.lang.String&nbsp;matchByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#matchByteSequence(java.lang.String[])">matchByteSequence</a></b>(java.lang.String[]&nbsp;matchByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#readByte()">readByte</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Reads one byte.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#readPositionRestore(int)">readPositionRestore</a></b>(int&nbsp;stackPointerReference)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;This method 
goes with the readPositionStore() method and the comments for that 
method should explain
 this method.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#readPositionStore()">readPositionStore</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Each time 
this method is called the current position is stored and data is 
buffered from that position
 onwards.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#setCaseInsensitive()">setCaseInsensitive</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;All methods called after a call to this method are case insensitive</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#setCaseSensitive()">setCaseSensitive</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;All methods 
called after a call to this method are case sensitive which is the 
default</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringLength(int)">stringLength</a></b>(int&nbsp;takeLength)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes the given number bytes from a stream.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByte(byte)">stringUntilByte</a></b>(byte&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByte(byte[])">stringUntilByte</a></b>(byte[]&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByte(char)">stringUntilByte</a></b>(char&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes from a stream until a certain byte is found.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByte(java.lang.String)">stringUntilByte</a></b>(java.lang.String&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByteSequence(byte[])">stringUntilByteSequence</a></b>(byte[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByteSequence(byte[][])">stringUntilByteSequence</a></b>(byte[][]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByteSequence(java.lang.String)">stringUntilByteSequence</a></b>(java.lang.String&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes from a stream until a certain byte sequence is found.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilByteSequence(java.lang.String[])">stringUntilByteSequence</a></b>(java.lang.String[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringUntilEndOfStream()">stringUntilEndOfStream</a></b>()</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes from a stream until the end of stream is reached.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileByte(byte)">stringWhileByte</a></b>(byte&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileByte(byte[])">stringWhileByte</a></b>(byte[]&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileByte(char)">stringWhileByte</a></b>(char&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes 
from a stream while its bytes are one of a set of given bytes.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileByte(java.lang.String)">stringWhileByte</a></b>(java.lang.String&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileNotByte(byte)">stringWhileNotByte</a></b>(byte&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileNotByte(byte[])">stringWhileNotByte</a></b>(byte[]&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileNotByte(char)">stringWhileNotByte</a></b>(char&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes 
from a stream while its bytes are NOT one of a set of given bytes.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;java.lang.String</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#stringWhileNotByte(java.lang.String)">stringWhileNotByte</a></b>(java.lang.String&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeLength(byte[],%20int)">takeLength</a></b>(byte[]&nbsp;take,
           int&nbsp;takeLength)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes the given number bytes from a stream.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;void</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeLength(java.io.OutputStream,%20int)">takeLength</a></b>(java.io.OutputStream&nbsp;take,
           int&nbsp;takeLength)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(byte[],%20byte)">takeUntilByte</a></b>(byte[]&nbsp;take,
              byte&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(byte[],%20byte[])">takeUntilByte</a></b>(byte[]&nbsp;take,
              byte[]&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(byte[],%20char)">takeUntilByte</a></b>(byte[]&nbsp;take,
              char&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes from a stream until a certain byte is found.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(byte[],%20java.lang.String)">takeUntilByte</a></b>(byte[]&nbsp;take,
              java.lang.String&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(java.io.OutputStream,%20byte)">takeUntilByte</a></b>(java.io.OutputStream&nbsp;take,
              byte&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(java.io.OutputStream,%20byte[])">takeUntilByte</a></b>(java.io.OutputStream&nbsp;take,
              byte[]&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(java.io.OutputStream,%20char)">takeUntilByte</a></b>(java.io.OutputStream&nbsp;take,
              char&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByte(java.io.OutputStream,%20java.lang.String)">takeUntilByte</a></b>(java.io.OutputStream&nbsp;take,
              java.lang.String&nbsp;untilByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(byte[],%20byte[])">takeUntilByteSequence</a></b>(byte[]&nbsp;take,
                      byte[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(byte[],%20byte[][])">takeUntilByteSequence</a></b>(byte[]&nbsp;take,
                      byte[][]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(byte[],%20java.lang.String)">takeUntilByteSequence</a></b>(byte[]&nbsp;take,
                      java.lang.String&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes from a stream until a certain byte sequence is found.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(byte[],%20java.lang.String[])">takeUntilByteSequence</a></b>(byte[]&nbsp;take,
                      java.lang.String[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(java.io.OutputStream,%20byte[])">takeUntilByteSequence</a></b>(java.io.OutputStream&nbsp;take,
                      byte[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(java.io.OutputStream,%20byte[][])">takeUntilByteSequence</a></b>(java.io.OutputStream&nbsp;take,
                      byte[][]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(java.io.OutputStream,%20java.lang.String)">takeUntilByteSequence</a></b>(java.io.OutputStream&nbsp;take,
                      java.lang.String&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilByteSequence(java.io.OutputStream,%20java.lang.String[])">takeUntilByteSequence</a></b>(java.io.OutputStream&nbsp;take,
                      java.lang.String[]&nbsp;untilByteSequence)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilEndOfStream(byte[])">takeUntilEndOfStream</a></b>(byte[]&nbsp;take)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes from a stream until the end of stream is reached.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeUntilEndOfStream(java.io.OutputStream)">takeUntilEndOfStream</a></b>(java.io.OutputStream&nbsp;take)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(byte[],%20byte)">takeWhileByte</a></b>(byte[]&nbsp;take,
              byte&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(byte[],%20byte[])">takeWhileByte</a></b>(byte[]&nbsp;take,
              byte[]&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(byte[],%20char)">takeWhileByte</a></b>(byte[]&nbsp;take,
              char&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes 
from a stream while its bytes are one of a set of given bytes.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(byte[],%20java.lang.String)">takeWhileByte</a></b>(byte[]&nbsp;take,
              java.lang.String&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(java.io.OutputStream,%20byte)">takeWhileByte</a></b>(java.io.OutputStream&nbsp;take,
              byte&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(java.io.OutputStream,%20byte[])">takeWhileByte</a></b>(java.io.OutputStream&nbsp;take,
              byte[]&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(java.io.OutputStream,%20char)">takeWhileByte</a></b>(java.io.OutputStream&nbsp;take,
              char&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileByte(java.io.OutputStream,%20java.lang.String)">takeWhileByte</a></b>(java.io.OutputStream&nbsp;take,
              java.lang.String&nbsp;whileByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(byte[],%20byte)">takeWhileNotByte</a></b>(byte[]&nbsp;take,
                 byte&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(byte[],%20byte[])">takeWhileNotByte</a></b>(byte[]&nbsp;take,
                 byte[]&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(byte[],%20char)">takeWhileNotByte</a></b>(byte[]&nbsp;take,
                 char&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Takes bytes 
from a stream while its bytes are NOT one of a set of given bytes.</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(byte[],%20java.lang.String)">takeWhileNotByte</a></b>(byte[]&nbsp;take,
                 java.lang.String&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(java.io.OutputStream,%20byte)">takeWhileNotByte</a></b>(java.io.OutputStream&nbsp;take,
                 byte&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(java.io.OutputStream,%20byte[])">takeWhileNotByte</a></b>(java.io.OutputStream&nbsp;take,
                 byte[]&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(java.io.OutputStream,%20char)">takeWhileNotByte</a></b>(java.io.OutputStream&nbsp;take,
                 char&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td align="right" valign="top" width="1%"><font size="-1">
<code>&nbsp;int</code></font></td>
<td><code><b><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html#takeWhileNotByte(java.io.OutputStream,%20java.lang.String)">takeWhileNotByte</a></b>(java.io.OutputStream&nbsp;take,
                 java.lang.String&nbsp;whileNotByte)</code>

<br>
&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;See first method of this name for comments</td>
</tr>
</tbody></table>
&nbsp;<a name="methods_inherited_from_class_java.lang.Object"><!-- --></a>
<table border="1" width="100%" cellpadding="3" cellspacing="0" summary="">
<tbody><tr bgcolor="#EEEEFF" class="TableSubHeadingColor">
<td><b>Methods inherited from class java.lang.Object</b></td>
</tr>
<tr bgcolor="white" class="TableRowColor">
<td><code>clone, equals, finalize, getClass, hashCode, notify, notifyAll, toString, wait, wait, wait</code></td>
</tr>
</tbody></table>
&nbsp;
<p>

<!-- ============ FIELD DETAIL =========== -->


<!-- ========= CONSTRUCTOR DETAIL ======== -->

<a name="constructor_detail"><!-- --></a>
</p><table border="1" width="100%" cellpadding="3" cellspacing="0" summary="">
<tbody><tr bgcolor="#CCCCFF" class="TableHeadingColor">
<td colspan="1"><font size="+2">
<b>Constructor Detail</b></font></td>
</tr>
</tbody></table>

<a name="InputStreamParser(java.io.InputStream, int)"><!-- --></a><h3>
InputStreamParser</h3>
<pre>public <b>InputStreamParser</b>(java.io.InputStream&nbsp;stream,
                         int&nbsp;powerOfTwoBufferSize)</pre>
<dl>
<dd>Constructor
<p>
</p></dd><dt><b>Parameters:</b></dt><dd><code>stream</code> - - the input stream to be read from. You should not access this stream directly at any time
 as the InputStreamParser has its own buffering which you would short cut, thus loosing characters.</dd><dd><code>powerOfTwoBufferSize</code> - Sets the buffer in the InputStreamParser to be two to the power of the value
 passed in. e.g. 8 gives a buffer size of 256, 10 gives 1024 etc. 1024 is normally plenty. You can use up to the
 buffer size minus one. You can overflow the buffer by using a 'string' method of this class to return a string
 that is bigger then the buffer size minus one. And you can overflow the buffer by passing in a byte seqence
 that is bigger then the buffer size minus one. Doing either will throw an InputStreamParserException.
 <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to the</poweroftwobuffersize-1></listing></dd></dl>

<!-- ============ METHOD DETAIL ========== -->

<a name="method_detail"><!-- --></a>
<table border="1" width="100%" cellpadding="3" cellspacing="0" summary="">
<tbody><tr bgcolor="#CCCCFF" class="TableHeadingColor">
<td colspan="1"><font size="+2">
<b>Method Detail</b></font></td>
</tr>
</tbody></table>

<a name="getTakenLength()"><!-- --></a><h3>
getTakenLength</h3>
<pre>public int <b>getTakenLength</b>()</pre>
<dl>
<dd>Where one of the 'take' methods of this class has been called, this method will return the number of bytes
 that were taken.
<p>
</p></dd><dd><dl>

<dt><b>Returns:</b></dt><dd>number of bytes taken in last 'take' method call</dd></dl>
</dd>
</dl>
<hr>

<a name="getReadLength()"><!-- --></a><h3>
getReadLength</h3>
<pre>public int <b>getReadLength</b>()</pre>
<dl>
<dd>This method will return the number of bytes
 that have been read.
<p>
</p></dd><dd><dl>

<dt><b>Returns:</b></dt><dd>number of bytes taken in last 'take' method call</dd></dl>
</dd>
</dl>
<hr>

<a name="getWhichByteOrSequence()"><!-- --></a><h3>
getWhichByteOrSequence</h3>
<pre>public int <b>getWhichByteOrSequence</b>()</pre>
<dl>
<dd>Where 'match' or 'until' methods were called. This method gives the index of the found byte or byte sequence
 in the array that was passed in.
<p>
</p></dd><dd><dl>

<dt><b>Returns:</b></dt><dd>Index in the array of the byte or byte sequence that lead the last method to terminate.
 This can be used to drive a switch statement. Indexes start at 0. -1 is returned if no terminating byte
 sequence was found.</dd></dl>
</dd>
</dl>
<hr>

<a name="setCaseInsensitive()"><!-- --></a><h3>
setCaseInsensitive</h3>
<pre>public void <b>setCaseInsensitive</b>()</pre>
<dl>
<dd>All methods called after a call to this method are case insensitive
<p>
</p></dd><dd><dl>
</dl>
</dd>
</dl>
<hr>

<a name="setCaseSensitive()"><!-- --></a><h3>
setCaseSensitive</h3>
<pre>public void <b>setCaseSensitive</b>()</pre>
<dl>
<dd>All methods called after a call to this method are case sensitive which is the default
<p>
</p></dd><dd><dl>
</dl>
</dd>
</dl>
<hr>

<a name="stringUntilByteSequence(java.lang.String)"><!-- --></a><h3>
stringUntilByteSequence</h3>
<pre>public java.lang.String <b>stringUntilByteSequence</b>(java.lang.String&nbsp;untilByteSequence)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream until a certain byte sequence is found. Looks for a single byte sequence or
 one of a number of possible byte sequences as termination markers. Throw away the found termination marker.
 The 'stringUntil' method family is identical to the 'takeUntil' family but returns a string as opposed
 to the number of characters read in.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>untilByteSequence</code> - if untilByteSequence is an array of arrays then each sub-array inputs one of the
 possible terminating byte sequences.
 if untilByteSequence is an array then it inputs the single terminating byte sequence.
 if untilByteSequence is an array of strings then each string inputs one of the
 possible terminating byte sequences.
 if untilByteSequence is an array then it inputs the single terminating byte sequence.
</dd><dt><b>Returns:</b></dt><dd>the string taken. (Note: Lenght limitation! See 'InputStreamParserException')

 Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte sequence was found.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a terminating byte sequence or returned string was
 longer than <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilByteSequence(java.lang.String[])"><!-- --></a><h3>
stringUntilByteSequence</h3>
<pre>public java.lang.String <b>stringUntilByteSequence</b>(java.lang.String[]&nbsp;untilByteSequence)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilByteSequence(byte[])"><!-- --></a><h3>
stringUntilByteSequence</h3>
<pre>public java.lang.String <b>stringUntilByteSequence</b>(byte[]&nbsp;untilByteSequence)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilByteSequence(byte[][])"><!-- --></a><h3>
stringUntilByteSequence</h3>
<pre>public java.lang.String <b>stringUntilByteSequence</b>(byte[][]&nbsp;untilByteSequence)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(byte[], java.lang.String)"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(byte[]&nbsp;take,
                                 java.lang.String&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream until a certain byte sequence is found. Looks for a single byte sequence or
 one of a number of possible byte sequences as termination markers. Throws away the found termination marker.
 The bytes are passed into the array or stream.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>take</code> - A byte array or an OutputStream in which to take the bytes.</dd><dd><code>untilByteSequence</code> - if untilByteSequence is an array of arrays then each sub-array inputs one of the
 possible terminating byte sequences.
 if untilByteSequence is an array then it inputs the single terminating byte sequence.
 if untilByteSequence is an array of strings then each string inputs one of the
 possible terminating byte sequences.
 if untilByteSequence is a string then it inputs the single terminating byte sequence.
</dd><dt><b>Returns:</b></dt><dd>the number of taken bytes.

 Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.


 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a terminating byte sequence was longer than
 <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(byte[], java.lang.String[])"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(byte[]&nbsp;take,
                                 java.lang.String[]&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(byte[], byte[])"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(byte[]&nbsp;take,
                                 byte[]&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(byte[], byte[][])"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(byte[]&nbsp;take,
                                 byte[][]&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(java.io.OutputStream, java.lang.String)"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(java.io.OutputStream&nbsp;take,
                                 java.lang.String&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(java.io.OutputStream, java.lang.String[])"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(java.io.OutputStream&nbsp;take,
                                 java.lang.String[]&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(java.io.OutputStream, byte[])"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(java.io.OutputStream&nbsp;take,
                                 byte[]&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByteSequence(java.io.OutputStream, byte[][])"><!-- --></a><h3>
takeUntilByteSequence</h3>
<pre>public int <b>takeUntilByteSequence</b>(java.io.OutputStream&nbsp;take,
                                 byte[][]&nbsp;untilByteSequence)
                          throws java.io.EOFException,
                                 java.io.IOException,
                                 <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilByte(char)"><!-- --></a><h3>
stringUntilByte</h3>
<pre>public java.lang.String <b>stringUntilByte</b>(char&nbsp;untilByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream until a certain byte is found. Looks for a single byte or
 one of a number of possible bytes as termination markers. Throws away the found termination marker.
 The 'stringUntil' method family is identical to the 'takeUntil' family but returns a string as opposed
 to the number of characters read in.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>untilByte</code> - if untilByte is an array of bytes then each byte is one of the
 possible terminating bytes.
 if untilByte is a byte then it inputs the single terminating byte.
 if untilByteSequence is a string then each character is one of the
 possible terminating bytes.
 if untilByteSequence is a character then it inputs the single terminating byte.
</dd><dt><b>Returns:</b></dt><dd>the string taken. (Note: Lenght limitation! See 'InputStreamParserException')

 Where a number of terminating bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a returned string was
 longer than <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to
 the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilByte(java.lang.String)"><!-- --></a><h3>
stringUntilByte</h3>
<pre>public java.lang.String <b>stringUntilByte</b>(java.lang.String&nbsp;untilByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilByte(byte)"><!-- --></a><h3>
stringUntilByte</h3>
<pre>public java.lang.String <b>stringUntilByte</b>(byte&nbsp;untilByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilByte(byte[])"><!-- --></a><h3>
stringUntilByte</h3>
<pre>public java.lang.String <b>stringUntilByte</b>(byte[]&nbsp;untilByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(byte[], char)"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(byte[]&nbsp;take,
                         char&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream until a certain byte is found. Looks for a single byte or
 one of a number of possible bytes as termination markers. Throws away the found termination marker.
 The bytes are passed into the array or stream.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>take</code> - A byte array or an OutputStream in which to take the bytes.</dd><dd><code>untilByte</code> - if untilByte is an array of bytes then each byte is one of the
 possible terminating bytes.
 if untilByte is a byte then it inputs the single terminating byte.
 if untilByteSequence is a string then each character is one of the
 possible terminating bytes.
 if untilByteSequence is a character then it inputs the single terminating byte.
</dd><dt><b>Returns:</b></dt><dd>the number of taken bytes.

 Where a number of terminating bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(byte[], java.lang.String)"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(byte[]&nbsp;take,
                         java.lang.String&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(byte[], byte)"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(byte[]&nbsp;take,
                         byte&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(byte[], byte[])"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(byte[]&nbsp;take,
                         byte[]&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(java.io.OutputStream, char)"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(java.io.OutputStream&nbsp;take,
                         char&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(java.io.OutputStream, java.lang.String)"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(java.io.OutputStream&nbsp;take,
                         java.lang.String&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(java.io.OutputStream, byte)"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(java.io.OutputStream&nbsp;take,
                         byte&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilByte(java.io.OutputStream, byte[])"><!-- --></a><h3>
takeUntilByte</h3>
<pre>public int <b>takeUntilByte</b>(java.io.OutputStream&nbsp;take,
                         byte[]&nbsp;untilByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringUntilEndOfStream()"><!-- --></a><h3>
stringUntilEndOfStream</h3>
<pre>public java.lang.String <b>stringUntilEndOfStream</b>()
                                        throws java.io.EOFException,
                                               java.io.IOException,
                                               <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream until the end of stream is reached.
 The bytes are passed into the array or stream.
 The 'stringUntil' method family is identical to the 'takeUntil' family but returns a string as opposed
 to the number of characters read in.
<p>
</p></dd><dd><dl>

<dt><b>Returns:</b></dt><dd>the string taken. (Note: Lenght limitation! See 'InputStreamParserException')

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a returned string was
 longer than <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to
 the constructor.
<dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.
</dd><dd><code>java.io.EOFException</code></dd></poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilEndOfStream(byte[])"><!-- --></a><h3>
takeUntilEndOfStream</h3>
<pre>public int <b>takeUntilEndOfStream</b>(byte[]&nbsp;take)
                         throws java.io.EOFException,
                                java.io.IOException,
                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream until the end of stream is reached.
 The bytes are passed into the array or stream.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>take</code> - A byte array or an OutputStream in which to take the bytes.
</dd><dt><b>Returns:</b></dt><dd>the number of taken bytes.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - although this exception is indicated as being thrown. This call will not throw it.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="takeUntilEndOfStream(java.io.OutputStream)"><!-- --></a><h3>
takeUntilEndOfStream</h3>
<pre>public int <b>takeUntilEndOfStream</b>(java.io.OutputStream&nbsp;take)
                         throws java.io.EOFException,
                                java.io.IOException,
                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByteSequence(java.lang.String)"><!-- --></a><h3>
ignoreUntilByteSequence</h3>
<pre>public int <b>ignoreUntilByteSequence</b>(java.lang.String&nbsp;untilByteSequence)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Ignores bytes from a stream until a certain byte sequence is found. Looks for a single byte sequence or
 one of a number of possible byte sequences as termination markers. Throws away the found termination marker.
 The ignored bytes are discarded.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>untilByteSequence</code> - <p>~ if untilByteSequence is an array of arrays then each sub-array inputs one of the
 possible terminating byte sequences.
 </p><p>~ if untilByteSequence is an array then it inputs the single terminating byte sequence.
 </p><p>~ if untilByteSequence is an array of strings then each string inputs one of the
 possible terminating byte sequences.
 </p><p>~ if untilByteSequence is a string then it inputs the single terminating byte sequence.
</p></dd><dt><b>Returns:</b></dt><dd>the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.


 Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a terminating byte sequence was longer than
 <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByteSequence(java.lang.String[])"><!-- --></a><h3>
ignoreUntilByteSequence</h3>
<pre>public int <b>ignoreUntilByteSequence</b>(java.lang.String[]&nbsp;untilByteSequence)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByteSequence(byte[])"><!-- --></a><h3>
ignoreUntilByteSequence</h3>
<pre>public int <b>ignoreUntilByteSequence</b>(byte[]&nbsp;untilByteSequence)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByteSequence(byte[][])"><!-- --></a><h3>
ignoreUntilByteSequence</h3>
<pre>public int <b>ignoreUntilByteSequence</b>(byte[][]&nbsp;untilByteSequence)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByte(char)"><!-- --></a><h3>
ignoreUntilByte</h3>
<pre>public int <b>ignoreUntilByte</b>(char&nbsp;untilByte)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Ignores bytes from a stream until a certain byte is found. Looks for a single byte or
 one of a number of possible bytes as termination markers. Throws away the found termination marker.
 The ignored bytes are discarded.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>untilByte</code> - if untilByte is an array of bytes then each byte is one of the
 possible terminating bytes.
 if untilByte is a byte then it inputs the single terminating byte.
 if untilByteSequence is a string then each character is one of the
 possible terminating bytes.
 if untilByteSequence is a character then it inputs the single terminating byte.
</dd><dt><b>Returns:</b></dt><dd>the index in the array of the byte that lead to the termination. This can be used to drive a switch
 statement. Indexes start at 0. -1 is returned if no terminating byte was found.

 Where a number of terminating bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByte(java.lang.String)"><!-- --></a><h3>
ignoreUntilByte</h3>
<pre>public int <b>ignoreUntilByte</b>(java.lang.String&nbsp;untilByte)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByte(byte)"><!-- --></a><h3>
ignoreUntilByte</h3>
<pre>public int <b>ignoreUntilByte</b>(byte&nbsp;untilByte)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreUntilByte(byte[])"><!-- --></a><h3>
ignoreUntilByte</h3>
<pre>public int <b>ignoreUntilByte</b>(byte[]&nbsp;untilByte)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileNotByte(char)"><!-- --></a><h3>
stringWhileNotByte</h3>
<pre>public java.lang.String <b>stringWhileNotByte</b>(char&nbsp;whileNotByte)
                                    throws java.io.EOFException,
                                           java.io.IOException,
                                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream while its bytes are NOT one of a set of given bytes. Checks for a single byte or
 one of a number of possible bytes in the stream.
 The 'stringWhileNotByte' method family is identical to the 'takeWhileNotByte' family but returns a string as opposed
 to the number of characters read in.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>whileNotByte</code> - <p>~ if whileNotByte is an array of bytes then each byte is one of the
 disallowed bytes.
 </p><p>~ if whileNotByte is a byte then it inputs the single disallowed byte.
 </p><p>~ if whileNotByte is a string then each character is one of the
 disallowed bytes.
 </p><p>~ if whileNotByte is a character then it inputs the single disallowed byte.
</p></dd><dt><b>Returns:</b></dt><dd>the string taken. (Note: Length limitation! See 'InputStreamParserException')

 Where a number of disallowed bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a returned string was
 longer than <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to
 the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileNotByte(java.lang.String)"><!-- --></a><h3>
stringWhileNotByte</h3>
<pre>public java.lang.String <b>stringWhileNotByte</b>(java.lang.String&nbsp;whileNotByte)
                                    throws java.io.EOFException,
                                           java.io.IOException,
                                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileNotByte(byte)"><!-- --></a><h3>
stringWhileNotByte</h3>
<pre>public java.lang.String <b>stringWhileNotByte</b>(byte&nbsp;whileNotByte)
                                    throws java.io.EOFException,
                                           java.io.IOException,
                                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileNotByte(byte[])"><!-- --></a><h3>
stringWhileNotByte</h3>
<pre>public java.lang.String <b>stringWhileNotByte</b>(byte[]&nbsp;whileNotByte)
                                    throws java.io.EOFException,
                                           java.io.IOException,
                                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(byte[], char)"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(byte[]&nbsp;take,
                            char&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream while its bytes are NOT one of a set of given bytes. Checks for a single byte or
 one of a number of possible bytes in the stream.
 The bytes are passed into the array or stream.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>whileNotByte</code> - <p>~ if whileNotByte is an array of bytes then each byte is one of the
 disallowed bytes.
 </p><p>~ if whileNotByte is a byte then it inputs the single disallowed byte.
 </p><p>~ if whileNotByte is a string then each character is one of the
 disallowed bytes.
 </p><p>~ if whileNotByte is a character then it inputs the single disallowed byte.
</p></dd><dt><b>Returns:</b></dt><dd>the number of taken bytes.

 Where a number of disallowed bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(byte[], java.lang.String)"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(byte[]&nbsp;take,
                            java.lang.String&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(byte[], byte)"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(byte[]&nbsp;take,
                            byte&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(byte[], byte[])"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(byte[]&nbsp;take,
                            byte[]&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(java.io.OutputStream, char)"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(java.io.OutputStream&nbsp;take,
                            char&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(java.io.OutputStream, java.lang.String)"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(java.io.OutputStream&nbsp;take,
                            java.lang.String&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(java.io.OutputStream, byte)"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(java.io.OutputStream&nbsp;take,
                            byte&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileNotByte(java.io.OutputStream, byte[])"><!-- --></a><h3>
takeWhileNotByte</h3>
<pre>public int <b>takeWhileNotByte</b>(java.io.OutputStream&nbsp;take,
                            byte[]&nbsp;whileNotByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileByte(char)"><!-- --></a><h3>
stringWhileByte</h3>
<pre>public java.lang.String <b>stringWhileByte</b>(char&nbsp;whileByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream while its bytes are one of a set of given bytes. Checks for a single byte or
 one of a number of possible bytes in the stream.
 The 'stringWhileByte' method family is identical to the 'takeWhileByte' family but returns a string as opposed
 to the number of characters read in.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>whileByte</code> - <p>~ if whileByte is an array of bytes then each byte is one of the
 allowed bytes.
 </p><p>~ if whileByte is a byte then it inputs the single allowed byte.
 </p><p>~ if whileByte is a string then each character is one of the
 allowed bytes.
 </p><p>~ if whileByte is a character then it inputs the single disallowed byte.
</p></dd><dt><b>Returns:</b></dt><dd>the string taken. (Note: Lenght limitation! See 'InputStreamParserException')

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a returned string was
 longer than <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to
 the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileByte(java.lang.String)"><!-- --></a><h3>
stringWhileByte</h3>
<pre>public java.lang.String <b>stringWhileByte</b>(java.lang.String&nbsp;whileByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileByte(byte)"><!-- --></a><h3>
stringWhileByte</h3>
<pre>public java.lang.String <b>stringWhileByte</b>(byte&nbsp;whileByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringWhileByte(byte[])"><!-- --></a><h3>
stringWhileByte</h3>
<pre>public java.lang.String <b>stringWhileByte</b>(byte[]&nbsp;whileByte)
                                 throws java.io.EOFException,
                                        java.io.IOException,
                                        <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(byte[], char)"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(byte[]&nbsp;take,
                         char&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes bytes from a stream while its bytes are one of a set of given bytes. Checks for a single byte or
 one of a number of possible bytes in the stream.
 The bytes are passed into the array or stream.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>whileByte</code> - <p>~ if whileByte is an array of bytes then each byte is one of the
 allowed bytes.
 </p><p>~ if whileByte is a byte then it inputs the single allowed byte.
 </p><p>~ if whileByte is a string then each character is one of the
 allowed bytes.
 </p><p>~ if whileByte is a character then it inputs the single allowed byte.
</p></dd><dt><b>Returns:</b></dt><dd>the number of taken bytes.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(byte[], java.lang.String)"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(byte[]&nbsp;take,
                         java.lang.String&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(byte[], byte)"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(byte[]&nbsp;take,
                         byte&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(byte[], byte[])"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(byte[]&nbsp;take,
                         byte[]&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(java.io.OutputStream, char)"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(java.io.OutputStream&nbsp;take,
                         char&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(java.io.OutputStream, java.lang.String)"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(java.io.OutputStream&nbsp;take,
                         java.lang.String&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(java.io.OutputStream, byte)"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(java.io.OutputStream&nbsp;take,
                         byte&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="takeWhileByte(java.io.OutputStream, byte[])"><!-- --></a><h3>
takeWhileByte</h3>
<pre>public int <b>takeWhileByte</b>(java.io.OutputStream&nbsp;take,
                         byte[]&nbsp;whileByte)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileByte(char)"><!-- --></a><h3>
ignoreWhileByte</h3>
<pre>public void <b>ignoreWhileByte</b>(char&nbsp;whileByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Ignores bytes from a stream while its bytes are one of a set of given bytes. Checks for a single byte or
 one of a number of possible bytes in the stream.
 The ignored bytes are discarded.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>whileByte</code> - <p>~ if whileByte is an array of bytes then each byte is one of the
 allowed bytes.
 </p><p>~ if whileByte is a byte then it inputs the single allowed byte.
 </p><p>~ if whileByte is a string then each character is one of the
 allowed bytes.
 </p><p>~ if whileByte is a character then it inputs the single allowed byte.
</p></dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileByte(java.lang.String)"><!-- --></a><h3>
ignoreWhileByte</h3>
<pre>public void <b>ignoreWhileByte</b>(java.lang.String&nbsp;whileByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileByte(byte)"><!-- --></a><h3>
ignoreWhileByte</h3>
<pre>public void <b>ignoreWhileByte</b>(byte&nbsp;whileByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileByte(byte[])"><!-- --></a><h3>
ignoreWhileByte</h3>
<pre>public void <b>ignoreWhileByte</b>(byte[]&nbsp;whileByte)
                     throws java.io.EOFException,
                            java.io.IOException,
                            <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileNotByte(char)"><!-- --></a><h3>
ignoreWhileNotByte</h3>
<pre>public int <b>ignoreWhileNotByte</b>(char&nbsp;whileNotByte)
                       throws java.io.EOFException,
                              java.io.IOException,
                              <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Ignores bytes from a stream while its bytes are NOT one of a set of given bytes. Checks for a single byte or
 one of a number of possible bytes in the stream.
 The ignored bytes are discarded.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>whileNotByte</code> - <p>~ if whileNotByte is an array of bytes then each byte is one of the
 disallowed bytes.
 </p><p>~ if whileNotByte is a byte then it inputs the single disallowed byte.
 </p><p>~ if whileNotByte is a string then each character is one of the
 disallowed bytes.
 </p><p>~ if whileNotByte is a character then it inputs the single disallowed byte.
</p></dd><dt><b>Returns:</b></dt><dd>the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.

 Where a number of disallowed bytes were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileNotByte(java.lang.String)"><!-- --></a><h3>
ignoreWhileNotByte</h3>
<pre>public int <b>ignoreWhileNotByte</b>(java.lang.String&nbsp;whileNotByte)
                       throws java.io.EOFException,
                              java.io.IOException,
                              <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileNotByte(byte)"><!-- --></a><h3>
ignoreWhileNotByte</h3>
<pre>public int <b>ignoreWhileNotByte</b>(byte&nbsp;whileNotByte)
                       throws java.io.EOFException,
                              java.io.IOException,
                              <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreWhileNotByte(byte[])"><!-- --></a><h3>
ignoreWhileNotByte</h3>
<pre>public int <b>ignoreWhileNotByte</b>(byte[]&nbsp;whileNotByte)
                       throws java.io.EOFException,
                              java.io.IOException,
                              <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="stringLength(int)"><!-- --></a><h3>
stringLength</h3>
<pre>public java.lang.String <b>stringLength</b>(int&nbsp;takeLength)
                              throws java.io.EOFException,
                                     java.io.IOException,
                                     <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes the given number bytes from a stream.
 The bytes are passed into the array or stream.
 The 'stringLength' method is identical to 'takeLength' but returns a string as opposed
 to the number of characters read in.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>takeLength</code> - The number of bytes to take
</dd><dt><b>Returns:</b></dt><dd>the string taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a returned string was
 longer than <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to
 the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="takeLength(byte[], int)"><!-- --></a><h3>
takeLength</h3>
<pre>public void <b>takeLength</b>(byte[]&nbsp;take,
                       int&nbsp;takeLength)
                throws java.io.EOFException,
                       java.io.IOException,
                       <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Takes the given number bytes from a stream.
 The bytes are passed into the array or stream.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>takeLength</code> - The number of bytes to take
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="takeLength(java.io.OutputStream, int)"><!-- --></a><h3>
takeLength</h3>
<pre>public void <b>takeLength</b>(java.io.OutputStream&nbsp;take,
                       int&nbsp;takeLength)
                throws java.io.EOFException,
                       java.io.IOException,
                       <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="ignoreLength(int)"><!-- --></a><h3>
ignoreLength</h3>
<pre>public void <b>ignoreLength</b>(int&nbsp;ignoreLength)
                  throws java.io.EOFException,
                         java.io.IOException,
                         <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Ignores the given number bytes from a stream.
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="matchByteSequence(java.lang.String)"><!-- --></a><h3>
matchByteSequence</h3>
<pre>public int <b>matchByteSequence</b>(java.lang.String&nbsp;matchByteSequence)
                      throws java.io.EOFException,
                             java.io.IOException,
                             <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i>
<p>
</p></dd><dd>Matches a stream, at the point it is at, to one of a number of possible byte sequences or a single byte sequence.
 Throws away the matched byte sequence if found.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>matchByteSequence</code> - <p>~ if matchByteSequence is an array of arrays then each sub-array inputs one of the possible
 matching byte sequences.
 </p><p>~ if matchByteSequence is an array then it inputs the single matching byte sequence.
 </p><p>~ if matchByteSequence is an array of strings then each string inputs one of the possible
 matching byte sequences.
 </p><p>~ if matchByteSequence is a string then it inputs the single matching byte sequence.
</p></dd><dt><b>Returns:</b></dt><dd>the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte sequence was found.

 Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte sequence was found.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - although this exception is indicated as being thrown. This call will not throw it.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - is thrown if a terminating byte sequence was longer than
 <listing>1&lt;<poweroftwobuffersize-1 <="" listing=""> bytes where powerOfTwoBufferSize is a number given to the constructor.</poweroftwobuffersize-1></listing></dd></dl>
</dd>
</dl>
<hr>

<a name="matchByteSequence(java.lang.String[])"><!-- --></a><h3>
matchByteSequence</h3>
<pre>public int <b>matchByteSequence</b>(java.lang.String[]&nbsp;matchByteSequence)
                      throws java.io.EOFException,
                             java.io.IOException,
                             <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i>
<p>
</p></dd><dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="matchByteSequence(byte[])"><!-- --></a><h3>
matchByteSequence</h3>
<pre>public int <b>matchByteSequence</b>(byte[]&nbsp;matchByteSequence)
                      throws java.io.EOFException,
                             java.io.IOException,
                             <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i>
<p>
</p></dd><dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="matchByteSequence(byte[][])"><!-- --></a><h3>
matchByteSequence</h3>
<pre>public int <b>matchByteSequence</b>(byte[][]&nbsp;matchByteSequence)
                      throws java.io.EOFException,
                             java.io.IOException,
                             <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i>
<p>
</p></dd><dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="matchByte(char)"><!-- --></a><h3>
matchByte</h3>
<pre>public int <b>matchByte</b>(char&nbsp;matchByte)
              throws java.io.EOFException,
                     java.io.IOException,
                     <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByte( matchByte, true );
 </listing></i>
<p>
</p></dd><dd>Matches a stream, at the point it is at, to one of a number of possible bytes or a single byte.
 Throws away the matched byte if found.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>matchByte</code> - <p>~ if matchByte is an array of bytes then each byte is one of the possible
 match bytes.
 </p><p>~ if matchByte is a single byte then it is the single match byte.
 </p><p>~ if matchByte is a string then each character is one of the possible
 match bytes.
 </p><p>~ if matchByte is a single character then it is the single match byte.
</p></dd><dt><b>Returns:</b></dt><dd>the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte sequence was found.

 Where a number of terminating sequences were passed in, a call to getWhichByteOrSequence() returns the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte sequence was found.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - although this exception is indicated as being thrown. This call will not throw it.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="matchByte(java.lang.String)"><!-- --></a><h3>
matchByte</h3>
<pre>public int <b>matchByte</b>(java.lang.String&nbsp;matchByte)
              throws java.io.EOFException,
                     java.io.IOException,
                     <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i>
<p>
</p></dd><dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="matchByte(byte)"><!-- --></a><h3>
matchByte</h3>
<pre>public int <b>matchByte</b>(byte&nbsp;matchByte)
              throws java.io.EOFException,
                     java.io.IOException,
                     <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByteSequence( matchByteSequence, true );
 </listing></i>
<p>
</p></dd><dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="matchByte(byte[])"><!-- --></a><h3>
matchByte</h3>
<pre>public int <b>matchByte</b>(byte[]&nbsp;matchByte)
              throws java.io.EOFException,
                     java.io.IOException,
                     <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><b>Deprecated.</b>&nbsp;<i>calls to this method should be replaced with calls to
 <listing> compareNextByte( matchByte, true );
 </listing></i>
<p>
</p></dd><dd>Matches a stream, at the point it is at, to one of a number of possible bytes.
 Throws away the matched byte if found.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>matchByte</code> - each byte is one of the possible match bytes.
</dd><dt><b>Returns:</b></dt><dd>the index in the array
 of the byte that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte sequence was found.

 A call to getWhichByteOrSequence() returns the index in the array
 of the one that lead to the termination. This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no terminating byte was found.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - although this exception is indicated as being thrown. This call will not throw it.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextEndOfStream()"><!-- --></a><h3>
compareNextEndOfStream</h3>
<pre>public boolean <b>compareNextEndOfStream</b>()
                               throws java.io.IOException,
                                      <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Looks ahead into the stream to see if we are at the end of the stream.
 Unlike most EOS functions, it is not
 necessary to read off the end of stream before this method returns true. Reading off the end of stream will throw
 an exception.
<p>
</p></dd><dd><dl>

<dt><b>Returns:</b></dt><dd>true if the next read would throw an EOSexception
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code> - although this exception is indicated as being thrown. This call will not
 throw it.</dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByteSequence(java.lang.String, boolean)"><!-- --></a><h3>
compareNextByteSequence</h3>
<pre>public int <b>compareNextByteSequence</b>(java.lang.String&nbsp;compareNextByteSequence,
                                   boolean&nbsp;ClearMatch)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Looks ahead into the stream to see if the first bytes in the stream will match one of the given byte sequences or 55
56
57
58
59
60
61
62
63
64
65
66
67
68
69
70
71
72
73
74
75
76
77
78
79
80
81
82
83
84
85
86
87
88
89
90
91
92
93
94
95
96
97
98
99
100
101
102
103
104
105
106
107
108
109
110
111
112
113
114
115
116
117
118
119
120
121
122
123
124
125
126
127
128
129
130
131
132
133
134
135
If you have an input stream and need to process the bytes coming in then this class provides the support you need. This class is ideal for extracting data from an input stream. The extracted data can be provided in byte arrays or or fed to any output stream or provided as strings. It can be used simply to extract bytes between two given delemiters, read simple record formats or it can serve to interpret far more complex syntaxes. Often you will be looking for a certain byte sequence or byte or reading to some other byte sequence or byte. Perhaps looking for one of a number of possible byte sequences. Bytes or byte sequences can be passed in as chars or strings making it very simple. This class provides you with an easy to use and very comprehensive set of methods that allow you to intelligently handle an incoming stream. You can use this class to extract data from almost any format you care to mention.
 parse.ignoreUntilByte()
 parse.ignoreUntilByteSequence()
 parse.ignoreWhileByte()
 parse.ignoreWhileNotByte()
 parse.compareNextByte()
 parse.compareNextByteSequence()
 parse.compareAbbreviatedNextByteSequence()
 parse.takeUntilByte()
 parse.takeUntilByteSequence()
 parse.takeUntilEndOfStream()
 parse.takeWhileByte()
 parse.takeWhileNotByte()
 parse.takeLength()
 parse.ignoreLength()
 parse.stringUntilByte()
 parse.stringUntilByteSequence()
 parse.stringWhileByte()
 parse.stringWhileNotByte()
 parse.stringLength()
 parse.readByte()
 

Primary methods can be divided into 'Take', 'Ignore' and 'Compare' methods. All the 'take' methods are mirrored by 'string' methods that do the same thing but rather then putting the results into an array or a stream. The results are returned as a string.

'Take' methods, take bytes while or until a contition is met, putting them into the given array or stream.
'String' methods, take bytes while or until a contition is met, returning them as a string.
'Ignore' methods, ignore/skip bytes while or until a condition is met.
'Compare' methods, skip bytes provided they match one of a number of given byte sequences or byte sets.

The conditions to be met are typically those below but readers should look at the comments for each method to fully appreciate what that method can do.

Byte sequences or single bytes can be passed in as strings and chars if prefered, in all the conditions below. It is often more useful that way.

'UntilByteSequence' will read or ignore bytes until (up to) one of a number of given byte sequences. The recognised byte sequence is discarded.
'UntilByte' will read or ignore bytes until (up to) one of a number of given byte values.
'UntilEndOfStream' will read bytes until end of file. There is no ignoreUntilEndOfStream
'WhileByte' will read or ignore bytes while they are one of a number of given byte values.
'WhileNotByte' will read or ignore bytes while they are NOT one of a number of given byte values.
'Length' will read or ignore some length of bytes

NOTE: Where a number of possible bytes or byte sequences are passed into a method in an array for matching or as part of the 'Until' condition then the index of the one used is returned. The index returned can be used in the original array to find the byte or byte sequence or can be used in a switch statement. -1 is returned if no match was found.

NOTE: All 'Until' methods dispose of the byte or sequence when they find it e.g. takeUntilByte will return having thrown away the byte it was able to match.
Protocol
Once the constructor has been called and a input stream reference passed in then any other method may be called at any point. The constructor also takes a parameter powerOfTwoBufferSize this will allow the parser to have a buffer of size 2 to the power of the number passed in. Thus if you pass in 8 you will get a buffer of 256. You should not do anything that would return a string larger then 255 characters on any string method. Also you must not look for any byte sequence longer than 255 characters or the buffer will overflow. If you need a bigger buffer, pass in a bigger number! Three exceptions can be thrown. InputStreamParserException - This is thrown when there is an irrecoverable error in the operation of the Input Stream Parser. Usually a buffer overflow. EOFException - This is thrown by this class when an end of stream is reached unexpectedly normally the compareNextEndOfStream methode can be used to avoid this. IOException - is passed straight through. There is currently no provision for any kind of time out. The user must therfore time out on their own thread if they are concerned about this.


Reliability

Testing
See the test class.
Internal Failure Effects
There are no known internal falures.
External Failure Immunity
Supplying incorrect parameter values will usually lead to an exception sooner or later. Direct accessing the stream passed into InputStreamParser WILL cause problems. InputStreamParser has its own internal buffer so you will lose characters by bypassing it. Also EndOfStream on the stream is not necessarily the same as EndOfStream on the InputStreamParser. This is of corse to the buffering of characters.

where an array is passed in, in a take method, if it does not contain sufficient space an exception will be thrown.
where an sequence was not found or matched an exception will be thrown.


Application

Warnings
If you mess with the input stream outside of this object it may cause problems, as the object may buffer bytes read from the stream, from time to time. These bytes will be read in when the next method is called and will disrupt the stream.

If you are expecting one of say 6000 possible byte sequences held in a database, it would not be a good idea to create an array of these and pass them into one of this classes methods. Although it could be done, ask yourself whether you could not, with the addition of a delemiter, read the sequence until the delemiter and then allow the database to do the comparison work.

Be aware that the 'UntilByteSequence' and 'UntilByte' will throw away the terminating sequence or terminating byte when they find it. If you want to do 'UntilByte' but preserve the terminating byte in the stream then use a 'WhileNot' method instead. When a 'WhileNot' method finds a terminating byte it leaves it in the stream.

When using this on top of an InputStream you may need to provide some sort of timeout or it can wait forever.

If you have a couple of sequences you are looking for then the methods will always look through trying to match the sequences provided in the order they were provided. e.g. 'CATERPILLAR' 'CAT' will return which ever is first in the UntilByteSequence array when the word 'CATERPILLER' is in the stream.


Efficiency
Currently this class has not been optimised for efficiency. Where you pass in a single terminating sequence it simply puts it into the first eliment of an array of terminating sequences and calls the method that handles multiple terminating sequences. This is not a huge overhead and will be improved in the future.
Application Examples

Reading CSV, HTTP and XML files
An example of XML, HTTP and CSV parsing is given in 'InputStreamParserTests.java' There is also a file of test data for it to read. 

Use Control + Shift + m to toggle the tab key moving focus. Alternatively, use esc then tab to move to the next interactive element on the page.
Attach files by dragging & dropping, selecting or pasting them.

 a single given byte sequence. Removes the bytes if ClearMatch is true.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>compareNextByteSequence</code> - <p>~ if compareNextByteSequence is an array of arrays then each sub-array inputs one of the possible
 byte sequences to compare.
 </p><p>~ if compareNextByteSequence is an array then it inputs the single byte sequence to compare.
 </p><p>~ if compareNextByteSequence is an array of strings then each string inputs one of the possible
 byte sequences to compare.
 </p><p>~ if compareNextByteSequence is a string then it inputs the single byte sequence to compare.</p></dd><dd><code>ClearMatch</code> - if true then any matched bytes will be removed from the stream. Otherwise they are preserved.
</dd><dt><b>Returns:</b></dt><dd>the index of the byte sequence sub-array in matchByteSequence. if matchByteSequence is a single array
 then 0. If no match was found then -1 is returned.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByteSequence(java.lang.String[], boolean)"><!-- --></a><h3>
compareNextByteSequence</h3>
<pre>public int <b>compareNextByteSequence</b>(java.lang.String[]&nbsp;compareNextByteSequence,
                                   boolean&nbsp;ClearMatch)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByteSequence(byte[], boolean)"><!-- --></a><h3>
compareNextByteSequence</h3>
<pre>public int <b>compareNextByteSequence</b>(byte[]&nbsp;compareNextByteSequence,
                                   boolean&nbsp;ClearMatch)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByteSequence(byte[][], boolean)"><!-- --></a><h3>
compareNextByteSequence</h3>
<pre>public int <b>compareNextByteSequence</b>(byte[][]&nbsp;matchSequence,
                                   boolean&nbsp;ClearMatch)
                            throws java.io.EOFException,
                                   java.io.IOException,
                                   <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByte(char, boolean)"><!-- --></a><h3>
compareNextByte</h3>
<pre>public int <b>compareNextByte</b>(char&nbsp;compareNextByte,
                           boolean&nbsp;ClearMatch)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Looks ahead into the stream to see if the first byte in the stream will match one of the given bytes or
 a single given byte. Removes the byte if ClearMatch is true.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>compareNextByte</code> - <p>~ if compareNextByte is an array then each sub-array inputs one of the possible
 bytes to compare.
 </p><p>~ if compareNextByte is a single byte then it inputs the single byte to compare.
 </p><p>~ if compareNextByteSequence is a string then each character inputs one of the possible
 bytes to compare.
 </p><p>~ if compareNextByte is a char then it inputs the single byte to compare.</p></dd><dd><code>ClearMatch</code> - if true then any matched byte will be removed from the stream. Otherwise it is preserved.
</dd><dt><b>Returns:</b></dt><dd>the index of the byte in the matchByteByte array. if matchByteByte is a single byte 0. If
 no match was found then -1 is returned.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByte(java.lang.String, boolean)"><!-- --></a><h3>
compareNextByte</h3>
<pre>public int <b>compareNextByte</b>(java.lang.String&nbsp;compareNextByte,
                           boolean&nbsp;ClearMatch)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByte(byte, boolean)"><!-- --></a><h3>
compareNextByte</h3>
<pre>public int <b>compareNextByte</b>(byte&nbsp;compareNextByte,
                           boolean&nbsp;ClearMatch)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareNextByte(byte[], boolean)"><!-- --></a><h3>
compareNextByte</h3>
<pre>public int <b>compareNextByte</b>(byte[]&nbsp;matchByte,
                           boolean&nbsp;ClearMatch)
                    throws java.io.EOFException,
                           java.io.IOException,
                           <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareAbbreviatedNextByteSequence(java.lang.String, java.lang.String, boolean)"><!-- --></a><h3>
compareAbbreviatedNextByteSequence</h3>
<pre>public int[] <b>compareAbbreviatedNextByteSequence</b>(java.lang.String&nbsp;matchSequence,
                                                java.lang.String&nbsp;abbreviators,
                                                boolean&nbsp;ClearMatch)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Looks ahead into the stream to see if the first bytes in the stream can be identified as an abbreviation for
 or full match for one of the given byte sequences. Removes the bytes from the stream if ClearMatch is true.

 An abbreviated byte sequence must match up to the point of where an abbreviation byte is found.
 For example 'Inc.' in the stream, would be accepted as an abbreviation for 'Incorporated' if full stop
 was defined as an abbreviator in the array of abbreviators passed into the method.
 Space can also be defined as an abbreviator so that 'Inc ' would be accepted. Where space is one of the
 abbreviators then end of stream is also considered as an abbreviator. So if the last three characters in the
 stream were 'Inc' then it would be accepted.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>matchSequence</code> - <p>~ if matchSequence is an array of arrays then each sub-array inputs one of the possible
 byte sequences to identify.
 </p><p>~ if matchSequence is an array then it inputs the single byte sequence to identify.
 </p><p>~ if matchSequence is an array of strings then each string inputs one of the possible
 byte sequences to identify.
 </p><p>~ if matchSequence is a string then it inputs the single byte sequence to identify.</p></dd><dd><code>abbreviators</code> - bytes that are considered to be valid abbreviaton characters in the stream.</dd><dd><code>ClearMatch</code> - if true then any matched bytes will be removed from the stream. Otherwise they are preserved.
</dd><dt><b>Returns:</b></dt><dd>the indexes of the byte sequence sub-arrays in matchSequence that are possable matches for the
 abbreviation in the stream. See below to look at what happens when a full match is found.

 A call to getWhichByteOrSequence() returns the index in the array of any full match if there is one.
 This can be used to drive a switch statement. Indexes start at 0.
 -1 is returned if no fully matching byte sequence was found.

 A call to getTakenLength() will return the number of characters taken.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareAbbreviatedNextByteSequence(java.lang.String[], java.lang.String, boolean)"><!-- --></a><h3>
compareAbbreviatedNextByteSequence</h3>
<pre>public int[] <b>compareAbbreviatedNextByteSequence</b>(java.lang.String[]&nbsp;matchSequence,
                                                java.lang.String&nbsp;abbreviators,
                                                boolean&nbsp;ClearMatch)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareAbbreviatedNextByteSequence(byte[], byte[], boolean)"><!-- --></a><h3>
compareAbbreviatedNextByteSequence</h3>
<pre>public int[] <b>compareAbbreviatedNextByteSequence</b>(byte[]&nbsp;matchSequence,
                                                byte[]&nbsp;abbreviators,
                                                boolean&nbsp;ClearMatch)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>See first method of this name for comments
<p>
</p></dd><dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="compareAbbreviatedNextByteSequence(byte[][], byte[], boolean)"><!-- --></a><h3>
compareAbbreviatedNextByteSequence</h3>
<pre>public int[] <b>compareAbbreviatedNextByteSequence</b>(byte[][]&nbsp;matchSequence,
                                                byte[]&nbsp;abbreviators,
                                                boolean&nbsp;ClearMatch)
                                         throws java.io.EOFException,
                                                java.io.IOException,
                                                <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd><dl>

<dt><b>Throws:</b>
</dt><dd><code>java.io.EOFException</code>
</dd><dd><code>java.io.IOException</code>
</dd><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="readByte()"><!-- --></a><h3>
readByte</h3>
<pre>public int <b>readByte</b>()
             throws java.io.EOFException,
                    java.io.IOException</pre>
<dl>
<dd>Reads one byte.
<p>
</p></dd><dd><dl>

<dt><b>Returns:</b></dt><dd>The byte read.
</dd><dt><b>Throws:</b>
</dt><dd><code>java.io.IOException</code> - is passed through.
</dd><dd><code>java.io.EOFException</code> - is thrown if an unexpected end of stream is reached. Use compareNextEndOfStream() to avoid
 this.</dd></dl>
</dd>
</dl>
<hr>

<a name="readPositionStore()"><!-- --></a><h3>
readPositionStore</h3>
<pre>public int <b>readPositionStore</b>()
                      throws <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>Each time this method is called the current position is stored and data is buffered from that position
 onwards. The readPositionRestore() method allows you to go back to a previously stored position.
 The positions are stored on a stack and so calls to store and restore can be nested.
 The stack is limited to 256 entries and an exception will be thrown if this is exceeded.

 Each call to store returns an integer that must be used as the parameter to the corresponding restore method.
 This integer holds an index into the stack. This means that you can restor to a specific stored position.
 When you restore then all positions stored after the position you restore to, will be lost and there entries
 on the stack effectively cleared. Thus you must never attempt to restore forwards of the current position!

 When you call restore with 0 as a parameter the stack will be cleared and the buffering will cease but
 the position will stay where it is. Note that 0 is never returned from the store method.

 IMPORTANT: As soon as a position is stored then data from that point on is held in the InputStreamParser buffer
 which can overflow. So never use a call to store without a corresponding call to restore. e.g. if you have
 code which branches on error conditions etc you must restore appropriatly.
<p>
</p></dd><dd><dl>

<dt><b>Returns:</b></dt><dd>stackPointerReference as passed into from readPositionRestore( )
</dd><dt><b>Throws:</b>
</dt><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<hr>

<a name="readPositionRestore(int)"><!-- --></a><h3>
readPositionRestore</h3>
<pre>public void <b>readPositionRestore</b>(int&nbsp;stackPointerReference)
                         throws <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></pre>
<dl>
<dd>This method goes with the readPositionStore() method and the comments for that method should explain
 this method.
<p>
</p></dd><dd><dl>
<dt><b>Parameters:</b></dt><dd><code>stackPointerReference</code> - as returned from readPositionStore( )
</dd><dt><b>Throws:</b>
</dt><dd><code><a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream">InputStreamParserException</a></code></dd></dl>
</dd>
</dl>
<!-- ========= END OF CLASS DATA ========= -->
<hr>


<!-- ======= START OF BOTTOM NAVBAR ====== -->
<a name="navbar_bottom"><!-- --></a>
<a href="#skip-navbar_bottom" title="Skip navigation links"></a>
<table border="0" width="100%" cellpadding="1" cellspacing="0" summary="">
<tbody><tr>
<td colspan="3" bgcolor="#EEEEFF" class="NavBarCell1">
<a name="navbar_bottom_firstrow"><!-- --></a>
<table border="0" cellpadding="0" cellspacing="3" summary="">
  <tbody><tr align="center" valign="top">
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/package-summary.html"><font class="NavBarFont1"><b>Package</b></font></a>&nbsp;</td>
  <td bgcolor="#FFFFFF" class="NavBarCell1Rev"> &nbsp;<font class="NavBarFont1Rev"><b>Class</b></font>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/package-tree.html"><font class="NavBarFont1"><b>Tree</b></font></a>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/deprecated-list.html"><font class="NavBarFont1"><b>Deprecated</b></font></a>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/index-all.html"><font class="NavBarFont1"><b>Index</b></font></a>&nbsp;</td>
  <td bgcolor="#EEEEFF" class="NavBarCell1">    <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/help-doc.html"><font class="NavBarFont1"><b>Help</b></font></a>&nbsp;</td>
  </tr>
</tbody></table>
</td>
<td align="right" valign="top" rowspan="3"><em>
</em>
</td>
</tr>

<tr>
<td bgcolor="white" class="NavBarCell2"><font size="-2">
&nbsp;PREV CLASS&nbsp;
&nbsp;<a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParserException.html" title="class in com.nexusalpha.utility.io.stream"><b>NEXT CLASS</b></a></font></td>
<td bgcolor="white" class="NavBarCell2"><font size="-2">
  <a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/index.html" target="_top"><b>FRAMES</b></a>  &nbsp;
&nbsp;<a href="https://tomdehavas.com/other/java/distribution/stream_lib/javadocs/com/nexusalpha/utility/io/stream/InputStreamParser.html" target="_top"><b>NO FRAMES</b></a>  &nbsp;
&nbsp;<script type="text/javascript">
  <!--
  if(window==top) {
    document.writeln('<A HREF="../../../../../allclasses-noframe.html"><B>All Classes</B></A>');
  }
  //-->
</script>
<noscript>
  <A HREF="../../../../../allclasses-noframe.html"><B>All Classes</B></A>
</noscript>

</font></td>
</tr>
<tr>
<td valign="top" class="NavBarCell3"><font size="-2">
  SUMMARY:&nbsp;NESTED&nbsp;|&nbsp;FIELD&nbsp;|&nbsp;<a href="#constructor_summary">CONSTR</a>&nbsp;|&nbsp;<a href="#method_summary">METHOD</a></font></td>
<td valign="top" class="NavBarCell3"><font size="-2">
DETAIL:&nbsp;FIELD&nbsp;|&nbsp;<a href="#constructor_detail">CONSTR</a>&nbsp;|&nbsp;<a href="#method_detail">METHOD</a></font></td>
</tr>
</tbody></table>

