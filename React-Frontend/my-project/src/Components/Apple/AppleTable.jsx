import React from "react";

const AppleTable = () => {
  const data = [
    { name: "MacBook Air", price: "$999", chip: "M2", battery: "18 hours" },
    { name: "MacBook Pro 14”", price: "$1,999", chip: "M3 Pro", battery: "22 hours" },
    { name: "MacBook Pro 16”", price: "$2,499", chip: "M3 Max", battery: "24 hours" },
  ];

  return (
    <div className="max-w-5xl mx-auto p-6">
      <table className="w-full border-collapse rounded-2xl overflow-hidden shadow-xl bg-white dark:bg-[#181818]">
        <thead>
          <tr className="bg-gray-200 dark:bg-[#222222] text-gray-700 dark:text-gray-300 text-lg">
            <th className="p-4 text-left">Sr.no.</th>
            <th className="p-4">Category Name</th>
            {/* <th className="p-4">Chip</th>
            <th className="p-4">Battery Life</th> */}
          </tr>
        </thead>
        <tbody>
          {data.map((item, index) => (
            <tr
              key={index}
              className="border-t border-gray-300 dark:border-gray-600 hover:bg-gray-100 dark:hover:bg-[#242424] transition-all"
            >
              <td className="p-4 font-semibold text-gray-900 dark:text-white">{item.name}</td>
              <td className="p-4 text-center text-gray-800 dark:text-gray-300">{item.price}</td>
              {/* <td className="p-4 text-center text-gray-800 dark:text-gray-300">{item.chip}</td>
              <td className="p-4 text-center text-gray-800 dark:text-gray-300">{item.battery}</td> */}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default AppleTable;
