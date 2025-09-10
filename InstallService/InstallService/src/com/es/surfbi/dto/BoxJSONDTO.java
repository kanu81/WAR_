package com.es.surfbi.dto;

import java.util.ArrayList;
import java.util.List;

import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

import com.es.surfbi.dao.IBoxDAO;

public class BoxJSONDTO
{
	public static String		JSON_NAME				= "text";
	public static String		JSON_ITEMS				= "items";
	public static String		JSON_SPRITE_CSS_CLASS	= "spriteCssClass";
	public static String		JSON_PATH				= "path";
	
	private String				name					= null;
	private String				spriteCSSClass			= null;
	private String				path					= null;
	private List<BoxJSONDTO>	items					= new ArrayList<BoxJSONDTO>();

	public BoxJSONDTO(String name, String spriteCSSClass, String path)
	{
		this.name = name;
		this.spriteCSSClass = spriteCSSClass;
		this.path = path;
	}

	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public String getSpriteCSSClass()
	{
		return spriteCSSClass;
	}

	public void setSpriteCSSClass(String spriteCSSClass)
	{
		this.spriteCSSClass = spriteCSSClass;
	}

	public String getPath()
	{
		return path;
	}

	public void setPath(String path)
	{
		this.path = path;
	}

	public void addItem(BoxJSONDTO boxJSONDTO)
	{
		items.add(boxJSONDTO);
	}

	public void addItem(String filePath)
	{
		System.out.println("Adding item: "+filePath+" to: "+path);
		if (filePath != null && (filePath = filePath.trim()).length() > 0)
		{
			if (filePath.startsWith(IBoxDAO.FILE_PATH_SEPARATOR))
			{
				filePath = filePath.substring(1, filePath.length());
			}
			String childName = null;
			String childItem = null;
			int index = filePath.indexOf(IBoxDAO.FILE_PATH_SEPARATOR);
			if (index != -1)
			{
				childName = filePath.substring(0, index);
				childItem = filePath.substring(index + 1, filePath.length()).trim();
			}
			else
			{
				childName = filePath;
			}

			/*if(childName!=null)
			{*/
				BoxJSONDTO childBoxJSONDTO = getChildItem(childName);
				if (childBoxJSONDTO == null)
				{
					System.out.println("Creating node ("+childName+","+path + IBoxDAO.FILE_PATH_SEPARATOR + childName+")");
					System.out.println("Child item:"+childItem);
					childBoxJSONDTO = new BoxJSONDTO(childName, getSpriteCSSClasName(childName), path + IBoxDAO.FILE_PATH_SEPARATOR + childName);
					addItem(childBoxJSONDTO);
				}
				if (childItem != null && childItem.length() > 0)
				{
					childBoxJSONDTO.addItem(childItem);
				}
			//}
		}
	}

	public JSONObject getJSON()
	{
		JSONObject boxJSON = new JSONObject();
		boxJSON.put(JSON_NAME, this.getName());
		JSONArray itemsJSONArray = getItemJSONArray();
		if(itemsJSONArray!=null)
		{
			boxJSON.put(JSON_ITEMS, itemsJSONArray);
		}
		boxJSON.put(JSON_SPRITE_CSS_CLASS, this.getSpriteCSSClass());
		boxJSON.put(JSON_PATH, this.getPath());
		return boxJSON;
	}

	public JSONArray getItemJSONArray()
	{
		JSONArray itemsJsonArray = null;
		for(BoxJSONDTO childBoxJSONDTO : items)
		{
			if(itemsJsonArray == null)
			{
				itemsJsonArray = new JSONArray();
			}
			itemsJsonArray.add(childBoxJSONDTO.getJSON());
		}
		return itemsJsonArray;
	}

	private BoxJSONDTO getChildItem(String childName)
	{
		System.out.println("Searching for child:"+childName);
		for (BoxJSONDTO boxJSONDTO : items)
		{
			if (boxJSONDTO.getName().equals(childName))
			{
				return boxJSONDTO;
			}
		}
		return null;
	}

	public static String getSpriteCSSClasName(String childName)
	{
		if (childName == null || (childName = childName.trim()).length() == 0)
			return null;

		int index = childName.indexOf(".");
		if (index != -1)
		{
			String fileExtn = childName.substring(index + 1, childName.length());
			if ("xls".equalsIgnoreCase(fileExtn) || "xlsx".equalsIgnoreCase(fileExtn))
			{
				return ("xls");
			}
			else if ("doc".equalsIgnoreCase(fileExtn) || "docx".equalsIgnoreCase(fileExtn))
			{
				return ("doc");
			}
			else if ("pdf".equalsIgnoreCase(fileExtn))
			{
				return ("pdf");
			}
			else if ("txt".equalsIgnoreCase(fileExtn))
			{
				return ("txt");
			}
			else if ("zip".equalsIgnoreCase(fileExtn))
			{
				return ("zip");
			}
			else if ("rar".equalsIgnoreCase(fileExtn) || "war".equalsIgnoreCase(fileExtn))
			{
				return ("rar");
			}
			else if ("sql".equalsIgnoreCase(fileExtn))
			{
				return ("sql");
			}
			else if ("html".equalsIgnoreCase(fileExtn))
			{
				return ("html");
			}
			else if ("png".equalsIgnoreCase(fileExtn) || "jpeg".equalsIgnoreCase(fileExtn) || "jpg".equalsIgnoreCase(fileExtn)
					|| "gif".equalsIgnoreCase(fileExtn) || "bmp".equalsIgnoreCase(fileExtn))
			{
				return ("image");
			}
			else
			{
				return ("unknown");
			}
		}
		else
		{
			return "rootfolder";
		}
	}

}
