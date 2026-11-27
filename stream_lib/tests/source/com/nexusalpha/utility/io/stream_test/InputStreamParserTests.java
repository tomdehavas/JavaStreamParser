package com.nexusalpha.utility.io.stream_test;

import junit.framework.TestCase;

import java.io.*;
import java.util.Date;

import com.nexusalpha.utility.io.stream.InputStreamParser;
import com.nexusalpha.utility.io.stream.InputStreamParserException;

/**
 * Created by IntelliJ IDEA.
 * User: Tom
 * Date: Mar 11, 2003
 * Time: 3:27:57 PM
 * To change this template use Options | File Templates.
 */
public class InputStreamParserTests extends TestCase
	{



	/**
	 * <br><h3>Reading XML, HTTP and CSV Files</h3>
	 * <p>
	 * This test case will read some XML, HTTP and CSV into variables and then print them out.
	 * Where a few simple formats need to
	 * be parsed this kind of thing is ideal. Where unknown formats need to be parsed then there might will be better
	 * ways of doing it. This  can support many formats for many kinds of input. As can be seen it expacts to handle to
	 * types of query.
	 * The file 'TestFileOfXML' is parsed.
	 *
	 */

	public void testReader1()  throws Exception
		{
		//Open the test file
		final String resourceName = "com/nexusalpha/utility/io/stream_test/"+ "TestFile1.txt" ;
		InputStream is = this.getClass().getClassLoader().getResourceAsStream(resourceName);

		//Create parser and working array
		InputStreamParser parse = new InputStreamParser(is,10);


		//Set up some variables to take results
		String StartLocation="";
		String EndLocation="";
		String StartTime="";
		String EndTime="";
		String RangeType="";




    try
			{
			loop: while(true)
				{
				parse.ignoreWhileByte("\t\r\n ");
				switch (parse.ignoreUntilByteSequence(new String[]{"<query>","start=","CSV","SMS"}) )
					{
					case 0:   //Quiry
						//From
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<from>",true);
						StartLocation = parse.stringUntilByteSequence("</from>");
						//to
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<to>",true);
						EndLocation = parse.stringUntilByteSequence("</to>");
						//start-time
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<start-time>",true);
						StartTime = parse.stringUntilByteSequence("</start-time>");
						//end-time
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<end-time>",true);
						EndTime = parse.stringUntilByteSequence("</end-time>");
						//range-type
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<range-type>",true);
						RangeType = parse.stringUntilByteSequence("</range-type>");
						System.out.print( "\nRead XML\n" );
						//end query
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("</query>",true);
						break;
					case 1: //http request
						StartLocation = parse.stringUntilByte("&");
						parse.ignoreUntilByteSequence("end=");
						EndLocation = parse.stringUntilByte("&");
						parse.ignoreUntilByteSequence("start-time=");
						StartTime = parse.stringUntilByte("&");
						parse.ignoreUntilByteSequence("end-time=");
						EndTime = parse.stringUntilByte("&");
						parse.ignoreUntilByteSequence("range-type=");
						RangeType = parse.stringUntilByte("\t\r\n ");
						System.out.print( "\nRead HTTP\n" );
						break;
					case 2: //CSV request
						parse.ignoreUntilByte(",");
						StartLocation = parse.stringUntilByte(",");
						EndLocation = parse.stringUntilByte(",");
						StartTime = parse.stringUntilByte(",");
						EndTime = parse.stringUntilByte(",");
						RangeType = parse.stringUntilByte("\t\r\n ");
						System.out.print( "\nRead CSV\n" );
						break;
					case 3: //SMS request
						String[] locationList= new String[] {"Rochester","Victoria","Strood","Stroud"};
						System.out.print( "\nRead SMS ============\n" );
						parse.setCaseInsensitive();
						while(0==parse.compareNextByte(" .",true))
							{
							int[] results=parse.compareAbbreviatedNextByteSequence( locationList, " .",true);
							if(parse.getWhichByteOrSequence()>0)
								System.out.print( "Full match "+locationList[parse.getWhichByteOrSequence()]+"\n" );
							for(int i=0; i<results.length; i++)
								System.out.print( "Part match "+locationList[results[i]]+"\n" );
							System.out.print( "\n" );
							}
						System.out.print( "\nRead SMS ---------\n" );
						parse.setCaseSensitive();
						break;
					default:   //unrecognised
						//Could hold code for unrecognised commands.
						//Currently they will be ignored if they don't contain the start words!
						System.out.print( "\nEOF\n" );
						return;
					}
				//Now lets look at the data
				System.out.print( StartLocation+"\n" );
				System.out.print( EndLocation+"\n" );
				System.out.print( StartTime+"\n" );
				System.out.print( EndTime+"\n" );
				System.out.print( RangeType+"\n" );
				} //End while
			} //End try
		catch( IOException  e )
			{
			//This also catches EOFException
			System.out.print(e);
			}
		catch( InputStreamParserException e )
			{
			System.out.print(e);
			}
		}
	//assertTrue("Expexted ten byts", array.length == 10 );


	/**
	 * <br><h3>Reading XML, HTTP and CSV Files</h3>
	 * <p>
	 * This test case will read some XML, HTTP and CSV into variables and then print them out.
	 * Unlike 'testReader1' it uses 'take' methods to return arrays which it then converts to strings.
	 * Where a few simple formats need to
	 * be parsed this kind of thing is ideal. Where unknown formats need to be parsed then there might will be better
	 * ways of doing it. This  can support many formats for many kinds of input. As can be seen it expacts to handle to
	 * types of query.
	 * The file 'TestFileOfXML' is parsed.
	 *
	 */

	public void testReader2()  throws Exception
		{
		//Open the test file
		final String resourceName = "com/nexusalpha/utility/io/stream_test/"+ "TestFile1.txt" ;
		InputStream is = this.getClass().getClassLoader().getResourceAsStream(resourceName);

		//Create parser and working array
		InputStreamParser parse = new InputStreamParser(is,10);
		byte[] lineArray=new byte[1024];   //Assumed no field is longer then 1024

		//Set up some variables to take results
		String StartLocation="";
		String EndLocation="";
		String StartTime="";
		String EndTime="";
		String RangeType="";
		int i;


    try
			{
			loop: while(true)
				{
				parse.ignoreWhileByte("\t\r\n ");
				switch (parse.ignoreUntilByteSequence(new String[]{"<query>","start=","CSV"}) )
					{
					case 0:   //Quiry
						//From
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<from>",true);
						i=parse.takeUntilByteSequence(lineArray, "</from>");
						StartLocation = new String(lineArray,0,i);
						//to
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<to>",true);
						i=parse.takeUntilByteSequence(lineArray, "</to>");
						EndLocation = new String(lineArray,0,i);
						//start-time
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<start-time>",true);
						i=parse.takeUntilByteSequence(lineArray, "</start-time>");
						StartTime = new String(lineArray,0,i);
						//end-time
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<end-time>",true);
						i=parse.takeUntilByteSequence(lineArray, "</end-time>");
						EndTime = new String(lineArray,0,i);
						//range-type
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("<range-type>",true);
						i=parse.takeUntilByteSequence(lineArray, "</range-type>");
						RangeType = new String(lineArray,0,i);
						System.out.print( "\nRead XML\n" );
						//end query
						parse.ignoreWhileByte("\t\r\n ");
						parse.compareNextByteSequence("</query>",true);
						break;
					case 1: //http request
						//From
						i=parse.takeUntilByte(lineArray,"&");
						StartLocation = new String(lineArray,0,i);
						//To
						parse.ignoreUntilByteSequence("end=");
						i=parse.takeUntilByte(lineArray,"&");
						EndLocation = new String(lineArray,0,i);
						//start-time
						parse.ignoreUntilByteSequence("start-time=");
						i=parse.takeUntilByte(lineArray,"&");
						StartTime = new String(lineArray,0,i);
						//end-time
						parse.ignoreUntilByteSequence("end-time=");
						i=parse.takeUntilByte(lineArray,"&");
						EndTime = new String(lineArray,0,i);
						//range-type
						parse.ignoreUntilByteSequence("range-type=");
						i=parse.takeUntilByte(lineArray,"\t\r\n ");
						RangeType = new String(lineArray,0,i);
						System.out.print( "\nRead HTTP\n" );
						break;
					case 2: //CSV request
						//From
						parse.ignoreUntilByte(",");
						i=parse.takeUntilByte(lineArray,",");
						StartLocation = new String(lineArray,0,i);
						//To
						i=parse.takeUntilByte(lineArray,",");
						EndLocation = new String(lineArray,0,i);
						//start-time
						i=parse.takeUntilByte(lineArray,",");
						StartTime = new String(lineArray,0,i);
						//end-time
						i=parse.takeUntilByte(lineArray,",");
						EndTime = new String(lineArray,0,i);
						//range-type
						i=parse.takeUntilByte(lineArray,"\t\r\n ");
						RangeType = new String(lineArray,0,i);
						System.out.print( "\nRead CSV\n" );
						break;
					default:   //unrecognised
						//Could hold code for unrecognised commands.
						//Currently they will be ignored if they don't contain the start words!
						System.out.print( "\nEOF\n" );
						return;
					}
				//Now lets look at the data
				System.out.print( StartLocation+"\n" );
				System.out.print( EndLocation+"\n" );
				System.out.print( StartTime+"\n" );
				System.out.print( EndTime+"\n" );
				System.out.print( RangeType+"\n" );
				} //End while
			} //End try
		catch( IOException  e )
			{
			//This also catches EOFException
			System.out.print(e);
			}
		catch( InputStreamParserException e )
			{
			System.out.print(e);
			}
		}
	//assertTrue("Expexted ten byts", array.length == 10 );





	private static InputStream StringToStream(String string)
		{
		return new ByteArrayInputStream(string.getBytes());
		}



	public void testGeneral()  throws Exception
		{

    //assertTrue("Expexted ten byts", array.length == 10 );

    //throw new RuntimeException();


			InputStream stream=StringToStream(
				"zzzz7914APPLE :;  :;ABC#8zzzzzxxxxxqqLETTEhhLETTERabcdefghiLEAGAjklLEAGALcaterpillerJANJANJAND");
			InputStreamParser parse;
			parse = new InputStreamParser(stream,8);
			byte[] readArray=new byte[1000];
			int i;


		//{{"hhjggh","jghhjh"}
      parse.ignoreWhileNotByte("1234567890");
			parse.takeWhileByte(readArray,"1234567890");
			//System.out.print( "HERE"+new String(readArray,0,4)+"\n" );

			assertTrue( "Test 1 failed: " + new String(readArray,0,4), new String(readArray,0,4).equals("7914") );

			assertTrue( "Test 2 failed: ", 0 == parse.compareNextByteSequence(new String[] {"APPLE","LETTER"},true) );

			parse.ignoreWhileByte(" ,.:;");

			assertTrue( "Test 3 failed: ", 3==(i=parse.takeUntilByte(readArray,"#*@")) );

			assertTrue( "Test 4 failed: ", new String(readArray,0,i).equals("ABC"));

			assertTrue( "Test 5 failed: ", 1==parse.compareNextByte("789",true));

		  assertTrue( "Test 6 failed: ", 1==parse.ignoreUntilByteSequence(new String[] {"LEAGAL","LETTER"}) );

		//assertTrue( "Test 7 failed: ", 0==parse.takeUntilByteSequence(readArray,parse.giveByteSequence("LEAGAL","LETTER")));
    //assertTrue( "Test 8 failed: ", new String(readArray,0,17).equals("abcdefghiLEAGAjkl") );


		assertTrue( "Test 7 failed: ", 17==(i=parse.takeUntilByteSequence(readArray,"LEAGAL")) );
		assertTrue( "Test 8 failed: ", new String(readArray,0,i).equals("abcdefghiLEAGAjkl") );

		assertTrue( "Test 9 failed: ", 0 == parse.compareNextByteSequence(new String[] {"caterpiller","cat"},true) );

		assertTrue( "Test 10 failed: ", 3 == parse.takeUntilByteSequence(readArray,"JANJAND") );
		assertTrue( "Test 11 failed: ", new String(readArray,0,3).equals("JAN") );

		  //parse.ignoreUntilByte(parse.giveByteSequence("1234567890"));
			//assertTrue( "Test 9 failed: ", new String(readArray,0,17).equals("abcdefghiLEAGAjkl") );

			//assertTrue( "Test 10 failed: ", new String(readArray,0,17).equals("abcdefghiLEAGAjkl") );

			//endArray[0]="apple".getBytes();
			//endArray[1]="letter".getBytes();
		//theMessage=new String(readArray);
		System.out.print( "DONE\n" );

    return;
		}



	public void testReadPositionMethods()  throws Exception
		{

    //assertTrue("Expexted ten byts", array.length == 10 );

    //throw new RuntimeException();


			InputStream stream=StringToStream(
				"The quick brown fox jumped over the lazy dog.");
			InputStreamParser parse;
			parse = new InputStreamParser(stream,8);
			byte[] readArray=new byte[1000];
			int i;


			assertTrue( "Test 1 failed: ", 0 == parse.compareNextByteSequence(new String[] {"The quick","dog"},true) );

			parse.ignoreWhileByte(" ");

			int p1=parse.readPositionStore();

			assertTrue( "Test 2 failed: ", 0 == parse.compareNextByteSequence(new String[] {"brown fox","over"},true) );

			parse.readPositionRestore(p1);

			assertTrue( "Test 3 failed: ", 0 == parse.compareNextByteSequence(new String[] {"brown fox","over"},true) );

			parse.ignoreWhileByte(" ");

		  //Now try two stack levels

			p1=parse.readPositionStore();
			assertTrue( "Test 4 failed: ", 0 == parse.compareNextByteSequence(new String[] {"jumped over","over"},true) );

				parse.ignoreWhileByte(" ");
				int p2=parse.readPositionStore();
				assertTrue( "Test 5 failed: ", 0 == parse.compareNextByteSequence(new String[] {"the","gg"},true) );
				parse.readPositionRestore(p2);
				assertTrue( "Test 6 failed: ", 0 == parse.compareNextByteSequence(new String[] {"the","gg"},true) );

			parse.readPositionRestore(p1);
			assertTrue( "Test 7 failed: ", 0 == parse.compareNextByteSequence(new String[] {"jumped over","over"},true) );

			//Now try two stack levels but a direct jump to base level

			parse.ignoreWhileByte(" ");
			p1=parse.readPositionStore();
			assertTrue( "Test 8 failed: ", 0 == parse.compareNextByteSequence(new String[] {"the lazy","over"},true) );

				parse.ignoreWhileByte(" ");
				p2=parse.readPositionStore();
				assertTrue( "Test 9 failed: ", 0 == parse.compareNextByteSequence(new String[] {"dog.","over"},true) );

			parse.readPositionRestore(p1);
			assertTrue( "Test 10 failed: ", 0 == parse.compareNextByteSequence(new String[] {"the lazy","over"},true) );
			return;
		}

	/**
	 * Bug identified by andrew being tested for
	 * @throws Exception
	 */
	public void testPossibleBug() throws Exception
		{
		String toTest = "" +
				"POST /index.html HTTP/1.1\n" +
				"Host: 127.0.0.1\n" +
				"Accept: text/xml\n" +
				"Content-Type: text/xml\n" +
				"Content-Length: 00\n" +
				"\n" +
				"<query version=\"0.1\">\n" +
					"<locations count=\"all\" name=\"test1\">\n" +
						"<name type=\"starts\">Lon</name>\n" +
					"</locations>\n" +
					"<services name=\"test2\">\n" +
						"<date type=\"after\">19/03/1980</date>\n" +
					"</services>\n" +
					"</query>";

		InputStream stream = StringToStream(toTest);

		InputStreamParser theParser = new InputStreamParser(stream, 10);

		String[] recordTypes = new String[]
			{
			"<services",
			"name=\"",
			"<date type=\"after\">",
			"</services>",
			};

		String queryName = "",
		       date = "";

		narrowing: while(true)
			{
			if(!theParser.compareNextEndOfStream())
				{
				switch(theParser.ignoreUntilByteSequence(recordTypes))
					{
					case 0:
						break;
					case 1:
						{
						queryName = theParser.stringUntilByte("\"");
						break;
						}
					case 2:
						{
						date = theParser.stringUntilByte("</date>");
						break;
						}
					case 3:
						{
						break narrowing;
						}
					}
				}
			}

		assertTrue("Bug 1 Test Case FAILED " + date, date.equals("19/03/1980"));
		}

	/**
	 * Bug identified by andrew being tested for
	 * @throws Exception
	 */
	public void testPossibleBug2() throws Exception
		{
		String toTest = "" +
				"POST /index.html HTTP/1.1\n" +
				"Host: 127.0.0.1\n" +
				"Accept: text/xml\n" +
				"Content-Type: text/xml\n" +
				"Content-Length: 00\n" +
				"\n" +
				"<query version=\"0.1\">\n" +
					"<locations count=\"all\" name=\"test1\">\n" +
						"<name type=\"starts\">Lon</name>\n" +
					"</locations>\n" +
					"<services name=\"test2\">\n" +
						"<date type=\"after\">19/03/1980</date>\n" +
					"</services>\n" +
					"</query>";

		InputStream stream = StringToStream(toTest);

		InputStreamParser theParser = new InputStreamParser(stream, 10);

		String[] recordTypes = new String[]
			{
			"<locations",
			"name=\"",
			"<name type=\"starts\">",
			"</locations>",
			};

		String queryName = "",
		       name = "";

		narrowing: while(true)
			{
			if(!theParser.compareNextEndOfStream())
				{
				switch(theParser.ignoreUntilByteSequence(recordTypes))
					{
					case 0:
						break;
					case 1:
						{
						queryName = theParser.stringUntilByte("\"");
						break;
						}
					case 2:
						{
						name = theParser.stringUntilByte("</name>");
						break;
						}
					case 3:
						{
						break narrowing;
						}
					}
				}
			}

		assertTrue("Bug 2 Test Case FAILED " + name, name.equals("Lon"));
		}







	/**
	 * Test to reproduce bug #162.
	 *
	 * @throws IOException
	 * @throws EOFException
	 */
    public void testIgnoreUntilByteSequenceBug() throws Exception
		{
		final byte[] sampleData = { 65, 84, 92, 81, 51, 13, 13, 10, 79, 75, 13, 10 };
		final byte[] theByteSequence = { 13, 10 };
		final CustomByteArrayInputStream customByteArrayInputStream = new CustomByteArrayInputStream( sampleData );
		final InputStreamParser inputStreamParser = new InputStreamParser( customByteArrayInputStream, 8 );
		inputStreamParser.ignoreUntilByteSequence( theByteSequence );
		assertTrue( "CustomByteArrayInputStream should be at position 8. Position is "+customByteArrayInputStream.getPosition(), customByteArrayInputStream.getPosition() == 8 );
		}

	/**
	 *  Class used in above test case. Basicly a ByteArrayInputStream that provides access to the current position.
	 */
	private static final class CustomByteArrayInputStream extends ByteArrayInputStream
		{
		public CustomByteArrayInputStream(byte buf[])
			{super(buf);}

		public CustomByteArrayInputStream(byte buf[], int offset, int length)
			{super(buf, offset, length);}

		int getPosition()
			{return this.pos;}
		}











	}
