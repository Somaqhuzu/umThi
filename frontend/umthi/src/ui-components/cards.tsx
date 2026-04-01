//import {useState} from "react";
import imgUrl from "../assets/react.svg"
import { Product } from "../utilities/models";

export default function ProductCard({name,description}:Product){
  console.log(name,description)
    return (
      <>
        <div className = "justify-items-center text-center sm:w-40 sm:h-40 md:w-48 md:h-48 border-2 border-solid border-red-500 rounded-lg">
            <div className="sm:w-40 sm:h-32 md:w-48 md:h-40 border-2 border-solid border-blue-200 rounded-lg p-1 bg-blue-100 flex justify-items-center">
              {imgUrl ? <img src={imgUrl as string } className="w-full"/>:<></>}
            </div>
            <p>{name}</p>
        </div>

      </>
    );
}

// export const GenericForm = ({
//   fields = [],
//   onSubmit,
//   initialValues = {},
//   validate = (formData: {}) => ({}),
//   onSuccess = () => {},
//   onError = (error: any) => {},
// }) => {
//   const [formData, setFormData] = useState(initialValues);
//   const [errors, setErrors] = useState({});
//   const [isSubmitting, setIsSubmitting] = useState(false);

//   const handleChange = (e: { target: { checked?: any; name?: any; value?: any; type?: any; }; }) => {
//     const { name, value, type } = e.target;
    
//     // Handle checkbox/radio differently
//     if (type === 'checkbox' || type === 'radio') {
//       const checked = e.target.checked;
//       setFormData(prev => ({
//         ...prev,
//         [name]: checked ? [...prev[name] || [], value] : 
//                    (prev[name] || []).filter(v => v !== value)
//       }));
//     } else {
//       setFormData(prev => ({ ...prev, [name]: value }));
//     }
//   };

//   const handleBlur = (e: { target: { name: any; }; }) => {
//     const { name } = e.target;
//     const fieldErrors = validate(formData);
//     setErrors(fieldErrors);
//   };

//   const handleSubmit = (e: { preventDefault: () => void; }) => {
//     e.preventDefault();
//     setIsSubmitting(true);
    
//     const fieldErrors = validate(formData);
//     setErrors(fieldErrors);

//     if (Object.keys(fieldErrors).length === 0) {
//       // Form is valid, submit data
//       onSubmit(formData)
//         .then(() => {
//           setIsSubmitting(false);
//           onSuccess();
//         })
//         .catch((error: any) => {
//           setIsSubmitting(false);
//           onError(error);
//         });
//     } else {
//       setIsSubmitting(false);
//     }
//   };

//   return (
//     <form onSubmit={handleSubmit} className="generic-form">
//       {fields.map(({ name, label, type = 'text', placeholder, required, options = [] }) => {
//         const value = formData[name] || '';
//         const error = errors[name];
//         const isRequired = required !== undefined ? required : true;

//         if (type === 'checkbox' || type === 'radio') {
//           const isChecked = Array.isArray(formData[name]) ? formData[name].includes(value) : formData[name];
//           return (
//             <div key={name} className="form-group">
//               <label>
//                 <input
//                   type={type}
//                   name={name}
//                   checked={isChecked}
//                   onChange={handleChange}
//                   onBlur={handleBlur}
//                   className="form-check-input"
//                 />
//                 {label}
//                 {isRequired && <span className="required">*</span>}
//               </label>
//             </div>
//           );
//         }

//         return (
//           <div className="form-group" key={name}>
//             <label>
//               {label}
//               {isRequired && <span className="required">*</span>}
//             </label>
//             <input
//               type={type}
//               name={name}
//               value={value}
//               onChange={handleChange}
//               onBlur={handleBlur}
//               placeholder={placeholder}
//               className={`form-control ${error ? 'is-invalid' : ''}`}
//               required={isRequired}
//             />
//             {error && <div className="invalid-feedback">{error}</div>}
//           </div>
//         );
//       })}

//       <button
//         type="submit"
//         disabled={isSubmitting}
//         className="btn btn-primary"
//       >
//         {isSubmitting ? 'Submitting...' : 'Submit'}
//       </button>
//     </form>
//   );
// };


